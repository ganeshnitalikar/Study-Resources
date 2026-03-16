// MathOp Delegate
// class MyMath
//    - static Sum()                -- delegate using new
//    - non static Subtract()       -- delegate using new
// local Multiply()                 -- delegate using new
// local Divide()                   -- delegate implicit conversion
// anonymous method - Modulus       -- delegate (int x, int y) { ... }
// lambda multiline - Math.Pow()    -- (x,y) => { ... }
// lambda oneliner - Expr bodied    -- (x,y) => int.Max(...)
// Multi-cast delegate
//   ptr += (x,y) => int.Min(...)
// Multi-cast delegate -- with Fn returning value
//   ptr.GetInvocationList()

namespace _06_Delegates
{
    // delegate - user defined type declaration
    delegate void MathOp(int a, int b);
    class MyMath
    {
        public void Subtract(int a, int b) {
            Console.WriteLine($"Subtract: {a} - {b} = {a - b}");
        }  
    }
    internal class Program
    {
        // static method
        public static void Add(int a, int b)
        {
            Console.WriteLine($"Add: {a} + {b} = {a + b}");
        }
        
        static void Main1(string[] args)
        {
            // declare delegate reference
            MathOp ptr1;
            // initialize delegate reference
            ptr1 = new MathOp(Program.Add); // static method -- ClassName.Method
            // call the fn via delegate
            ptr1(22, 7);

            MyMath myMath = new MyMath();
            MathOp ptr2 = new MathOp(myMath.Subtract); // non-static method -- objName.Method
            ptr2(22, 7);

            /*static*/ void Multiply(int a , int b) // Local method
            {
                Console.WriteLine($"Multiply: {a} * {b} = {a * b}");
            }
            MathOp ptr3 = new MathOp(Multiply);
            ptr3(22, 7);

            void Divide(int a, int b) // Local method
            {
                Console.WriteLine($"Divide: {a} / {b} = {(double)a / b}");
            }
            MathOp ptr4 = Divide; // using new for delegate is not compulsory - implicit conversion
            ptr4(22, 7);

            // delegate to anonymouse method
            MathOp ptr5 = delegate (int a, int b)
            {
                Console.WriteLine($"Modulus: {a} % {b} = {a % b}");
            };
            ptr5(22, 7);

            // delegate to lambda expr (multi-line block)
            MathOp ptr6 = (a, b) =>
            {
                int res = (int)Math.Pow(a, b);
                Console.WriteLine($"Pow({a}, {b}) = {res}");
            };
            ptr6(2, 5);

            // delegate to lambda expr -- one liner -- expression bodied
            MathOp ptr7 = (a, b) => Console.WriteLine($"Max({a}, {b}) = {int.Max(a,b)}");
            ptr7(22, 7);

            Console.WriteLine("=======================================================");
            // Multi-cast delegate
            MathOp ptr = ptr1;
            ptr += ptr2;
            ptr += ptr3;
            ptr += ptr4;
            ptr += ptr5;
            ptr += ptr6;
            ptr += ptr7;
            ptr += (a, b) => Console.WriteLine($"Min({a}, {b}) = {int.Min(a, b)}");
            //ptr -= ptr2;
            //ptr -= ptr4;
            //ptr -= ptr6;
            ptr(6, 4);
        }
        static void Main(string[] args)
        {
            MathRetOp ptr = (a,b) => a + b;
            ptr += (a, b) => a - b;
            ptr += (a, b) => a * b;

            //int res = ptr(22, 7); // only returns result of last delegate
            //Console.WriteLine("Result: " + res); // 154
            foreach(MathRetOp op in ptr.GetInvocationList())
            {
                int ret = op(22, 7);
                Console.WriteLine("Result: " + ret);
            }
        }
    }
    delegate int MathRetOp(int a, int b);
}







