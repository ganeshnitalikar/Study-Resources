namespace _06_Methods
{
    class MyInt // reference type
    {
        public int Num { get; set; }
    }
    internal class Program
    {
        public static void Swap1(int x, int y)
        {
            int t = x; x = y; y = t;
            Console.WriteLine($"Swap1 - x = {x}, y = {y}"); // 20, 10
        }
        public static void Swap2(MyInt x, MyInt y)
        {
            int t = x.Num; x.Num = y.Num; y.Num = t;
            Console.WriteLine($"Swap2 - x = {x.Num}, y = {y.Num}"); // 20, 10
        }
        public static void Swap3(ref int x, ref int y)
        {
            int t = x; x = y; y = t;
            Console.WriteLine($"Swap3 - x = {x}, y = {y}"); // 20, 10
        }
        static void Main1(string[] args)
        {
            int n1 = 10, n2 = 20;
            Console.WriteLine($"Before Swap1 - n1 = {n1}, n2 = {n2}"); // 10, 20
            // by default, primitive (value) types are passed by value -- args are "copied"
            Swap1(n1, n2);
            // any change in formal args are not reflected in actual args
            Console.WriteLine($"After  Swap1 - n1 = {n1}, n2 = {n2}\n"); // 10, 20

            MyInt n3 = new MyInt() { Num = 10 }, n4 = new MyInt() { Num = 20 };
            Console.WriteLine($"Before Swap2 - n3 = {n3.Num}, n4 = {n4.Num}"); // 10, 20
            // by default, class (ref) types are passed by ref -- args addr are sent
            Swap2(n3, n4);
            // any change in formal args are reflected in actual args
            Console.WriteLine($"After  Swap2 - n3 = {n3.Num}, n4 = {n4.Num}\n"); // 20, 10

            int n5 = 10, n6 = 20;
            Console.WriteLine($"Before Swap3 - n5 = {n5}, n6 = {n6}"); // 10, 20
            // primitive (value) types are can be passed by ref using "ref" keyword
            Swap3(ref n5, ref n6);
            // any change in formal args are reflected in actual args
            Console.WriteLine($"After  Swap3 - n5 = {n5}, n6 = {n6}\n"); // 10, 20

        }
        static void Main2(string[] args)
        {
            int num1 = 22, num2 = 0;
            double res;
            if(Divide(num1, num2, out res))
                Console.WriteLine("Result: " + res);
            else
                Console.WriteLine("Divisor cannot be Zero");
        }
        public static bool Divide(int num, int den, out double result)
        {
            result = 0; // out param must be initialized by the called fn
            if(den == 0)
                return false;
            result = (double)num / den;
            return true;
        }
        static void Main(string[] args)
        {
            string greet = "Hi";
            // Local function
            /*static*/ void PrintInfo(string name, int age, string addr="Anywhere", string email="Unknown")
            {
                greet = greet.ToUpper();
                Console.WriteLine($"{greet}, {name}. Age={age}, Addr={addr}, Email={email}");
            }
            PrintInfo("James", 65, "London", "james@bond.com");
                // calling PrintInfo() using positional arg -- as per arg seq
            PrintInfo(age: 45, name: "Ironman", email: "test", addr: "USA");
                // calling PrintInfo() using named arg -
                // arg value associated with name of the arg -- more readable
                // arg can be passed in any sequence
            PrintInfo("Batman", 40, email: "test", addr: "USA");
                // first two args are passed positional -- by seq
                // next two args are passed by name
            Console.WriteLine("greet => " + greet);
            PrintInfo("James Bond", 60);
                // calling PrintInfo() using default args
                // the not passed args will get their default values
                // all default args must be at the end.
        }
    }
}
