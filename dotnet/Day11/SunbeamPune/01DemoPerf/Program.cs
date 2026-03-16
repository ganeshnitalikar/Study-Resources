using System.Diagnostics;
using System.Linq.Expressions;
using System.Xml.Linq;

namespace _01DemoPerf
{
    delegate bool MyDelegate(int i);
    delegate q MyDelegate<p,q>(p i);
    internal class Program
    {
        static void Main(string[] args)
        {
            #region Normal Call
            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();
            //bool result = Check(200);
            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} " , stopwatch.ElapsedTicks);
            //Console.WriteLine(result);

            #endregion

            #region Call Via MyDelegate

            //MyDelegate pointer = new MyDelegate(Check);

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();
            //bool result = pointer(200);
            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} ", stopwatch.ElapsedTicks);
            //Console.WriteLine(result);

            #endregion

            #region Call Via MyDelegate + Anonymous Method

            //MyDelegate pointer = delegate (int i)
            //                        {
            //                            return i > 20;
            //                        };

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();
            //bool result = pointer(200);
            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} ", stopwatch.ElapsedTicks);
            //Console.WriteLine(result);


            #endregion

            #region Call Via MyDelegate<P,Q> + Anonymous Method

            //MyDelegate<int,bool> pointer = delegate (int i)
            //                        {
            //                            return i > 20;
            //                        };

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();
            //bool result = pointer(200);
            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} ", stopwatch.ElapsedTicks);
            //Console.WriteLine(result);


            #endregion

            #region Call Via Func + Anonymous Method

            //Func<int, bool> pointer = delegate (int i)
            //                        {
            //                            return i > 20;
            //                        };

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();
            //bool result = pointer(200);
            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} ", stopwatch.ElapsedTicks);
            //Console.WriteLine(result);


            #endregion

            #region Call Via Func + Lambada Expression

            //Func<int, bool> pointer = (i)=> {
            //                                    return i > 20;
            //                                };

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();
            //bool result = pointer(200);
            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} ", stopwatch.ElapsedTicks);
            //Console.WriteLine(result);


            #endregion

            #region Call Via Compiled Expression Tree

            ////1. Create Expression Tree
            //Expression<Func<int, bool>> tree = (i) => i > 20;

            ////2: Compile Expression Tree
            //Func<int, bool> pointer = tree.Compile();

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();

            ////3: Execute Compile Expression Tree
            //bool result = pointer(200);
            //pointer(300);
            //pointer(400);
            //pointer(500);
            //pointer(600);
            //pointer(700);

            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0} ", stopwatch.ElapsedTicks);
            //Console.WriteLine(result);


            #endregion

            #region LINQ Perf

            //var emps = new List<Emp>() 
            //{
            //  new Emp (){ No = 1, Name = "Akash", Address = "Pune"},
            //  new Emp (){ No = 2, Name = "Yuvraj", Address = "Gadchiroli"},
            //  new Emp (){ No = 3, Name = "Yogesh", Address = "Indore"},
            //  new Emp (){ No = 4, Name = "Vaibhav", Address = "Haridwar"},
            //  new Emp (){ No = 5, Name = "Yashraj", Address = "Nasik"},
            //  new Emp (){ No = 6, Name = "Rup", Address = "Nasik"},
            //  new Emp (){ No = 7, Name = "Tushar", Address = "Nasik"}
            //};


            //Demo 1

            //var result = (from emp in emps
            //              where emp.Address == "Nasik"
            //              select emp);//.ToList();

            //emps.Add(new Emp() { No = 8, Name = "Pushkar", Address = "Nasik" });

            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.Name  + " - " + item.Address) ;
            //}



            //Demo 2
            //var result = emps.Where((emp) => { return emp.Address == "Nasik"; });


            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.Name  + " - " + item.Address) ;
            //}


            //Demo 3


            //var result = (from emp in emps
            //              where emp.Address == "Nasik"
            //              select new { ENo = emp.No, EName = emp.Name });

            //var result = emps.Where((emp) => { return emp.Address == "Nasik"; })
            //                 .Select((emp)=>
            //                            {
            //                                return new
            //                                {
            //                                    ENo = emp.No,
            //                                    EName = emp.Name
            //                                };
            //                            });


            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.ENo + item.EName);
            //}

            //foreach (var name in result)
            //{
            //    Console.WriteLine(name);
            //}


            //Demo 4

            //var depts = new List<Dept>() 
            //{
            //    new Dept(){ DNo = 10, DName = "IT", DLocation = "Chennai" },
            //    new Dept(){ DNo = 20, DName = "HR", DLocation = "Banglore" },
            //    new Dept(){ DNo = 30, DName = "Admin", DLocation = "Pune" }
            //};
            //var emps = new List<Emp>()
            //{
            //  new Emp (){ No = 1, Name = "Akash", Address = "Pune", DNo = 10},
            //  new Emp (){ No = 2, Name = "Yuvraj", Address = "Gadchiroli", DNo = 10},
            //  new Emp (){ No = 3, Name = "Yogesh", Address = "Indore", DNo = 20},
            //  new Emp (){ No = 4, Name = "Vaibhav", Address = "Haridwar", DNo = 20},
            //  new Emp (){ No = 5, Name = "Yashraj", Address = "Nasik" , DNo = 20},
            //  new Emp (){ No = 6, Name = "Rup", Address = "Nasik", DNo = 30},
            //  new Emp (){ No = 7, Name = "Tushar", Address = "Nasik", DNo = 30}
            //};

            //var result = from emp in emps
            //             from dept in depts
            //             where emp.DNo == dept.DNo
            //             select new
            //             {
            //                 EName = emp.Name,
            //                 DName = dept.DName,
            //                 EAddress = emp.Address,
            //                 DLocation = dept.DLocation
            //             };


            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.EName + " - " + item.DName);
            //}



            #endregion

            Console.ReadLine();
        }

        

        //public static bool Check(int i)
        //{
        //    return i > 20;
        //}
    }
    public class Emp
    {
        public int No { get; set; }
        public string Name { get; set; }
        public string Address { get; set; }

        public int DNo { get; set; }
    }

    public class Dept
    {
        public int DNo { get; set; }
        public string DName { get; set; }
        public string DLocation { get; set; }
    }

}



