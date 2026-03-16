using System.Collections;

namespace _06_LegacyCollections
{
    internal class Program
    {
        // ArrayList
        // flexible - can store any type - object
        // grow/shrink at runtime
        // internally -- dynamically growing array
        // fast index-based access
        static void Main1(string[] args)
        {
            ArrayList list = new ArrayList();
            list.Add(11);
            list.Add(3.14);
            list.Add(true);
            list.Add("DAC");
            list.Add(DateTime.Now);
            list.Add(true);
            list.Insert(2, "Sunbeam");
            list.RemoveAt(6);
            // sequential access
            foreach (object ele in list)
            {
                Console.WriteLine("Element: " + ele);
            }
            // random access -- using indexer syntax
            //   using indexes with objects
            for(int i=0; i<list.Count; i++)
            {
                Console.WriteLine("Element[i]: " + list[i]);
            }
        }

        // Hashtable -- Key-value pair -- Fast searching by Key
        static void Main(string[] args)
        {
            Hashtable map = new Hashtable();
            map.Add(1, "John");
            map.Add(5, "Steve");
            map.Add(3, "Bill");
            map.Add(2, "Elon");
            //map.Add(3, "Sundar"); // ArgumentException: Item has already been added
            Console.Write("Enter Roll: ");
            int roll = Convert.ToInt32(Console.ReadLine());
            string value = (string)map[roll];
                // if key found, its value is returned; otherwise null is returned.
            Console.WriteLine("Found: " + value);
        }
    }
}
