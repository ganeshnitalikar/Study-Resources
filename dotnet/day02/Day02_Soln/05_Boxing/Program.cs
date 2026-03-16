namespace _05_Boxing
{
    internal class Program
    {
        static void Main1(string[] args)
        {
            // Java Autoboxing Feature
            //   In Java, primitive types are not objects.
            //   To treat primitive types as objects, Java have wrapper classes.
            //   Till Java 1.4 -- Programmer need explicit casting/coding to convert
            //      primitive type to wrapper types & vice-versa.
            //   Java 5.0 -- Auto-boxing feature
            //      implicit conversion from primitive to wrapper and reverse.

            // C# Boxing and Unboxing Concept
            //  C# primitive types are implicitly converted to CTS types.
            //      e.g. int <--> Int32
            //  Primitive type variable is also an Object (of Value type).
            int num1 = 123;      // int is value type
            object obj = num1;   // object is reference type
                                 //     value type to ref type -- Boxing (auto)
                                 //     Upcasting
            int num2 = (int)obj; // ref type to value type -- Unboxing
                                 //     Downcasting -- explicit casting is mandatory
            Console.WriteLine("num2: " + num2);
        }
        static void Main(string[] args)
        {
            // ArrayList is internally list of "Objects".
            System.Collections.ArrayList list1 = new System.Collections.ArrayList();
            list1.Add(1); // int --> object --- Auto-Boxing
            list1.Add(2);
            list1.Add(3);
            foreach (object obj in list1)
            {
                int num = (int)obj; // object --> int -- Unboxing
                Console.WriteLine("list1 elem -- " + num);
            }
            
            // C# 2.0 generic collections allows value types
            // No boxing/unboxing needed to use collections with primitive types
            // very fast
            System.Collections.Generic.List<int> list2 = new System.Collections.Generic.List<int>();
            list2.Add(1);
            list2.Add(2);
            list2.Add(3);
            foreach(int num in list2)
            {
                Console.WriteLine("list2 elem -- " + num);
            }
        }
    }
}
