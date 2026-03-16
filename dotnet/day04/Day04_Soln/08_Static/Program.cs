
using System.Runtime.CompilerServices;

namespace _08_Static
{
    // static imports - using static System.Console.

    // const fields - compile time initialized 
    //      - cannot be static
    // readonly field - one time initialization
    // static constructor, static methods

    // [System.Runtime.CompilerServices.ModuleInitializer]
    //  Method auto-executed when assembly is loaded in CLR for first time.

    // Singleton class FileLogger
    //  using File.AppendAllText()

    // extension method of the MyClass
    // rule 1: the first arg must be object of MyClass with "this" keyword
    // rule 2: must be static method of the static class (top-level)

    // operator overloading in C# class/struct
    //  - must be static method named as operator(sign).
    //  - number of args must be as per the operator requirement i.e. unary, binary.
    //  - not all operators can be overloaded.
    // e.g. op+(), op==(), op!=(),  

    internal class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Hello, World!");
        }
    }
}
