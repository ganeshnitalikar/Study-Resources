using System.Diagnostics;

namespace _00DemoThreading
{
    internal class Program
    {
        static void Main(string[] args)
        {
            #region Single Threaded Program 18691 ms
            ////Console.WriteLine("Main is executed by Thread with ID = " + Thread.CurrentThread.ManagedThreadId);

            //Console.WriteLine("Start");

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();

            //for (int i = 0; i < 10; i++)
            //{
            //    DoSomething();
            //}

            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0}",stopwatch.ElapsedMilliseconds );
            //Console.WriteLine("End");
            #endregion

            #region Multi Threaded Program on average single CPU 4153 ms
            //Console.WriteLine("Main is executed by Thread with ID = " + Thread.CurrentThread.ManagedThreadId);

            //Console.WriteLine("Start");

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();

            //List<Thread> threads = new List<Thread>();  

            //for (int i = 0; i < 10; i++)
            //{
            //    Thread thread = new Thread(new ThreadStart(DoSomething));
            //    thread.Start();
            //    threads.Add(thread);
            //}

            //foreach (var thread in threads)
            //{
            //    thread.Join();
            //}


            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0}", stopwatch.ElapsedMilliseconds);
            //Console.WriteLine("End");
            #endregion

            #region Explicit Parallel Programmng using Task Parallel Library (TPL) 5213 ms
            //Console.WriteLine("Main is executed by Thread with ID = " + Thread.CurrentThread.ManagedThreadId);

            //Console.WriteLine("Start");

            //Stopwatch stopwatch = new Stopwatch();
            //stopwatch.Start();

            //List<Task> tasks = new List<Task>();

            //for (int i = 0; i < 10; i++)
            //{
            //    Task task = new  Task(DoSomething);
            //    task.Start();
            //    tasks.Add(task);
            //}
            //Task.WaitAll(tasks.ToArray());


            //stopwatch.Stop();
            //Console.WriteLine("Time taken = {0}", stopwatch.ElapsedMilliseconds);
            //Console.WriteLine("End");
            #endregion

            #region Implicit Parallel Programming 

            #region PLINQ : Parallel LINQ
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


            //var result = (from emp in emps.AsParallel()
            //              where emp.Address == "Nasik"
            //              select emp);


            //foreach (var item in result)
            //{
            //    Console.WriteLine(item.Name + " - " + item.Address);
            //}
            #endregion

            #region Parallel Loop : ForEach

            //Demo 1
            //string path = "C:\\Windows\\System32";

            //string[] allFiles = Directory.GetFiles(path);

            //List<string> files = new List<string>();    

            //foreach (string file in allFiles) 
            //{
            //    if (file.Contains(".rs"))
            //    {
            //        files.Add(file);
            //    }
            //}

            //foreach (var item in files)
            //{
            //    Console.WriteLine(item);
            //}


            //Demo 2
            //string path = "C:\\Windows\\System32";

            //string[] allFiles = Directory.GetFiles(path);
            //List<string> files = new List<string>();

            //Parallel.ForEach(allFiles, (file) => {
            //    if (file.Contains(".rs"))
            //    {
            //        files.Add(file);
            //    }
            //});

        
            //foreach (var item in files)
            //{
            //    Console.WriteLine(item);
            //}


            #endregion

            #endregion

            Console.ReadLine();
        }

        public static void DoSomething()
        {

            //Console.WriteLine("DOSomething is executed by Thread with ID = " + Thread.CurrentThread.ManagedThreadId);

            for (int i = 0; i < 100000; i++)
            {
                for(int j = 0; j <10000;j++)
                {
                    //Do nothing
                }
            }
        }
    }

    public class Emp
    {
        public int No { get; set; }
        public string Name { get; set; }
        public string Address { get; set; }
    }

}
