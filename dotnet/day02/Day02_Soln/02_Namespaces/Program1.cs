global using TreeSpace;
/*
"global using" statement
    - Must be on the top -- like all other "using" statements.
    - The namespace need not to be imported in each file of the project.
        - It is globally imported in C# project.
*/

// Linked List
namespace ListSpace
{
    class Node
    {

    }
}

namespace ListSpace
{
    class List
    {
        public void Add(int val)
        {
            Console.WriteLine($"List.Add({val}) is called.");
        }
    }
}

// Tree
namespace TreeSpace
{
    class Node
    {
    }

    class Tree
    {
        public void Add(int val)
        {
            Console.WriteLine($"Tree.Add({val}) is called.");
        }
    }
}


namespace _02_Namespaces
{
    internal class Program1
    {
        static void Main(string[] args)
        {
            // NamespaceName.ClassName
            ListSpace.Node n1 = new ListSpace.Node();
            ListSpace.List l1 = new ListSpace.List();
            l1.Add(11);
            l1.Add(22);
            
            // Tree & Node accessed directly because,
            // using TreeSpace is written on the top.
            Node n2 = new Node();
            Tree t2 = new Tree();
            t2.Add(10);
            t2.Add(20);
        }
    }
}

/*
+ Namespaces are logical containers (for types - classes, interfaces, ...).
    - Better code organization.
    - Namespaces are hierarchial (nested).
        - System
            |- System.Data
                  |- System.Data.SqlClient
                  |- System.Data.Oledb
    - Avoid name conflics
        - Can keep two classes with same name in different namespace.
            - e.g. Node class in ListSpace and TreeSpace.
    - To access namespace members
        - NamespaceName.ClassName
    - "using" statement will import the namespace,
        so that members can be accessed directly.

+ For each project by default one namespace created by Visual Studio.
    - One project (assembly) may contain multiple namespace.
    - Namespace can be split in the same file or across the files.
    - Namespace can also split across the assemblies.
*/