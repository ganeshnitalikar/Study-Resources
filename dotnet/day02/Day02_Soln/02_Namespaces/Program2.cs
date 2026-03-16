//using TreeSpace;
//  No need to import explicitly if "global using" done in other file.

// implicit using -- Most common namespaces are auto-imported.
//  System, System.Collections, ...
// implicit using are by default enabled in project properties.
//  <ImplicitUsings>enable</ImplicitUsings>

using Gen = System.Collections.Generic;
// Namespace alias -- Shorthand name for the namespace.

namespace _02_Namespaces
{
    internal class Program2
    {
        static void Main(string[] args)
        {
            Tree t3 = new Tree();
            t3.Add(100);
            t3.Add(200);
            Console.WriteLine("Hello DAC!");

            Gen.List<int> list = new Gen.List<int>();
            list.Add(111);
            list.Add(222);
        }
    }
}
