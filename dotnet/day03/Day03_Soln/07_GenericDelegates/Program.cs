// user-defined generic delegates
//delegate void Consumer<T>(T obj);   // like Java Consumer
//  Console.WriteLine()
//delegate T Supplier<T>();           // like Java Supplier
//  new Random().next()
//delegate R Function<T, R>(T obj);   // like Java Function
//  int.Parse()
//delegate bool Condition<T>(T obj);  // like Java Predicate
//  Even/Odd

// demo of "built-in" generic delegates
// delegate void Action<T>(T obj);
//      Console.WriteLine()
// delegate R Func<T,R>(T obj);
//      int.Parse()
// delegate R Func<R>();
//      new Random().next()
// delegate bool Predicate<T>(T obj);
//      Even/Odd

namespace _07_GenericDelegates
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Hello, World!");
        }
    }
}
