// Non-Genric class - ObjBox
//      - obj
//      - Get(), Set()
// Generic class - Box<T>
//      - obj
//      - Get(), Set() -- Generic methods
//      - Display() -- Non-generic method (okay)
// static Generic method
//      - Swap<T>()
// Non-Generic class - Util
//      - Swap<T>() - Generic method -- allowed
// using Generic Interfaces
//      - IComparable & IComparer
//      - Emp array sorting
// Generic constraints
//      static T GetMax<T>(T a, T b) where T : IComparable<T> { ... }
//          - String object comparison
//          - Emp object comparison
//          - Student object comparison -- Not allowed -- Not IComparable
// Generic constraints
//      static T CreateObj<T>() where T : class, new()
//      

using System.Collections;
using System.Collections.Generic;

namespace _05_Generics
{
    class ObjBox
    {
        private object obj;
        public void Set(object obj) { this.obj = obj; }
        public object Get() { return this.obj; }
    }
    internal class Program
    {
        static void Main1(string[] args)
        {
            // generic programming using Object class.
            ObjBox b1 = new ObjBox();
            b1.Set("DAC");
            string v1 = (string)b1.Get();
            Console.WriteLine("b1 Value: " + v1);

            ObjBox b2 = new ObjBox();
            b2.Set("123");
            //int v2 = (int)b2.Get(); // may cause InvalidCastExpception
            //Console.WriteLine("b2 Value: " + v2);

            // Limitation: code is not type-safe
            //  i.e. type checking is not done at compile time.
        
            ArrayList nums = new ArrayList();
            nums.Add(11);
            nums.Add(22);
            nums.Add("33"); // No error while add/set
            foreach (object num in nums)
            {
                int n = (int)num; // Casting error while get
                Console.WriteLine("List Elem: " + n);
            }
        }

        class Box<T>
        {
            private T obj;
            public void Set(T obj) { this.obj = obj; }
            public T Get() { return this.obj; }
            public void Display()
            {
                Console.WriteLine("obj = " + obj);
            }
        }

        static void Main2(string[] args)
        {
            // generic programming using Object class.
            Box<string> b1 = new Box<string>();
            b1.Set("DAC");
            string v1 = b1.Get();
            Console.WriteLine("b1 Value: " + v1);

            Box<int> b2 = new Box<int>();
            //b2.Set("123"); // Error: compile time check -- must pass int
            b2.Set(123);
            int v2 = b2.Get(); 
            Console.WriteLine("b2 Value: " + v2);

            List<int> nums = new List<int>();
            nums.Add(11);
            nums.Add(22);
            nums.Add(33);
            //nums.Add("44"); // Error: compile time check -- must pass int
            foreach(int n in nums)
                Console.WriteLine(n);
        }

        // generic static method
        public static void Swap<T>(ref T a, ref T b)
        {
            T t = a;
            a = b;
            b = t;
        }
        static void Main3(string[] args)
        {
            int n1 = 10, n2 = 20;
            Console.WriteLine($"Before Swap(): n1 = {n1}, n2 = {n2}");
            Swap(ref n1, ref n2); // internally T = int
            Console.WriteLine($" After Swap(): n1 = {n1}, n2 = {n2}");

            double n3 = 1.1, n4 = 2.2;
            Console.WriteLine($"Before Swap(): n3 = {n3}, n4 = {n4}");
            Swap(ref n3, ref n4); // internally T = double
            Console.WriteLine($" After Swap(): n3 = {n3}, n4 = {n4}");

            string s1 = "DAC", s2 = "DMC";
            Console.WriteLine($"Before Swap(): s1 = {s1}, s2 = {s2}");
            Swap(ref s1, ref s2); // internally T = string
            Console.WriteLine($" After Swap(): s1 = {s1}, s1 = {s2}");
        }

        class Util // non-generic class
        {
            // generic non-static method
            public void Swap<T>(ref T a, ref T b)
            {
                T t = a;
                a = b;
                b = t;
            }
        }
        static void Main4(string[] args)
        {
            Util util = new Util();
            int n1 = 10, n2 = 20;
            Console.WriteLine($"Before Swap(): n1 = {n1}, n2 = {n2}");
            util.Swap(ref n1, ref n2); // internally T = int
            Console.WriteLine($" After Swap(): n1 = {n1}, n2 = {n2}");

            double n3 = 1.1, n4 = 2.2;
            Console.WriteLine($"Before Swap(): n3 = {n3}, n4 = {n4}");
            util.Swap(ref n3, ref n4); // internally T = double
            Console.WriteLine($" After Swap(): n3 = {n3}, n4 = {n4}");

            string s1 = "DAC", s2 = "DMC";
            Console.WriteLine($"Before Swap(): s1 = {s1}, s2 = {s2}");
            util.Swap(ref s1, ref s2); // internally T = string
            Console.WriteLine($" After Swap(): s1 = {s1}, s1 = {s2}");
        }

        class Emp : IComparable<Emp>
        {
            public int Id {  get; set; }
            public string Name { get; set; }
            public double Salary { get; set; }
            public override bool Equals(object obj)
            {
                if(obj is Emp)
                {
                    Emp other = (Emp)obj;
                    return this.Id == other.Id;
                }
                return false;
            }

            // Conventionally, CompareTo() compares two objects on the basis of
            //  identity of the object i.e. fields defining equality of the object.
            public int CompareTo(Emp other)
            {
                // if this is same as other, return 0
                // if this is greater than other, return +ve
                // if this is smaller than other, return -ve
                int diff = this.Id - other.Id;
                return diff;
            }

            public override string ToString()
            {
                return $"Emp: Id={this.Id}, Name={this.Name}, Salary={this.Salary}";
            }
        }
        class EmpNameComparer : IComparer<Emp>
        {
            public int Compare(Emp e1, Emp e2)
            {
                int diff = e1.Name.CompareTo(e2.Name);
                return diff;
            }
        }
        class EmpSalComparerDesc : IComparer<Emp>
        {
            public int Compare(Emp e1, Emp e2)
            {
                // if e1 is same as e2, return 0
                // if e1 is greater than e2, return +ve
                // if e1 is smaller than e2, return -ve
                int diff = e1.Salary.CompareTo(e2.Salary);
                return -diff;
            }
        }
        // generic interfaces -- IComparable<>, IComparer<>
        static void Main5(string[] args)
        {
            Emp[] arr = new Emp[5]
            {
                new Emp { Id = 2, Name = "John", Salary = 2000.0 },
                new Emp { Id = 5, Name = "Mark", Salary = 1500.0 },
                new Emp { Id = 1, Name = "Steve", Salary = 3500.0 },
                new Emp { Id = 4, Name = "Peter", Salary = 4000.0 },
                new Emp { Id = 3, Name = "Tony", Salary = 3000.0 }
            };
            Console.WriteLine("\nEmps Sorted By Id");
            Array.Sort(arr);
            foreach (Emp e in arr)
                Console.WriteLine(e);
 
            Console.WriteLine("\nEmps Sorted By Name");
            Array.Sort(arr, new EmpNameComparer());
            foreach (Emp e in arr)
                Console.WriteLine(e);

            Console.WriteLine("\nEmps Sorted By Salary Desc");
            Array.Sort(arr, new EmpSalComparerDesc());
            foreach (Emp e in arr)
                Console.WriteLine(e);
        }
        // write a generic method, that will compare given two objects of same type
        // and return max -- comparison is made on basis of IComparable.
        public static T GetMax<T>(T a, T b) where T:IComparable<T> 
        {
            //IComparable<T> ac = (IComparable<T>)a;
            IComparable<T> ac = a;
            if (ac.CompareTo(b) > 0)
                return a;
            else
                return b;
        }
        static void Main6(string[] args)
        {
            string s1 = "ABC", s2 = "XYZ";
            string maxStr = GetMax(s1, s2);
            Console.WriteLine("Max Str: " + maxStr);

            double d1 = 2.2, d2 = 1.1;
            double maxDouble = GetMax(d1, d2);
            Console.WriteLine("Max Double: " + maxDouble);

            Emp e1 = new Emp() { Id = 1, Name = "E1", Salary = 1000.0 };
            Emp e2 = new Emp() { Id = 2, Name = "E2", Salary = 2000.0 };
            Emp maxEmp = GetMax(e1, e2);
            Console.WriteLine("Max Emp: " + maxEmp);

            //Student st1 = new Student() { Roll = 4, Name = "S1", Marks = 65 };
            //Student st2 = new Student() { Roll = 2, Name = "S2", Marks = 68 };
            //Student maxStud = GetMax(st1, st2);
            //Console.WriteLine("Max Stud: " + maxStud);
        }

         class Student
        {
            public int Roll { get; set; }
            public string Name { get; set; }
            public double Marks { get; set; }
        }

        public static T CreateObject<T>() where T : class, new()
        {
            return new T();
        }
        static void Main(string[] args)
        {
            Student obj =  CreateObject<Student>();
            Console.WriteLine("Student Object: " + obj);
        }
    }
}
