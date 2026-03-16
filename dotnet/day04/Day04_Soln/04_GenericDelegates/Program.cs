// user-defined generic delegates
//delegate void Consumer<T>(T obj);   // like Java Consumer
//      Console.WriteLine()
//delegate T Supplier<T>();           // like Java Supplier
//      new Random().next()
//delegate R Function<T, R>(T obj);   // like Java Function
//      int.Parse()
//delegate bool Condition<T>(T obj);  // like Java Predicate
//      is Even ?

// "built-in" generic delegates
// delegate void Action<T>(T obj);
//      Console.WriteLine()
// delegate R Func<T,R>(T obj);
//      int.Parse()
// delegate R Func<R>();
//      new Random().next()
// delegate bool Predicate<T>(T obj);
//      is Odd ?

namespace _04_GenericDelegates
{
    internal class Program
    {
        delegate void Consumer<T>(T value);
        delegate T Supplier<T>();
        delegate R Function<T,R>(T arg);
        delegate bool Condition<T>(T arg);
        static void Main1(string[] args)
        {
            // user defined delegates -- similar to Java functional interfaces
            Consumer<string> cons = Console.WriteLine;
            cons("Hello, DAC!!");

            Random r = new Random();
            Supplier<int> supp = r.Next;
            Console.WriteLine("Random: " + supp());

            Function<string,int> convert = int.Parse;
            int num = convert("123");
            Console.WriteLine("Converted Num: " + num);

            Condition<int> IsEven = (n) => n % 2 == 0;
            Console.WriteLine("IsEven(13): " + IsEven(13));
        }

        // C# built-in generic delegates
        static void Main(string[] args)
        {
            Action<string> cons = Console.WriteLine;
            cons("Hello, Sunbeam!");

            Random r = new Random();
            Func<int> supp = r.Next;
            Console.WriteLine("Random: " + supp());

            Func<string, int> convert = int.Parse;
            int num = convert("123");
            Console.WriteLine("Converted Num: " + num);

            Predicate<int> IsOdd = (n) => n % 2 != 0;
            Console.WriteLine("IsOdd(49): " + IsOdd(49));
        }
    }
}
