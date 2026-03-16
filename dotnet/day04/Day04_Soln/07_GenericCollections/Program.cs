using System.Collections.Immutable;

namespace _07_GenericCollections
{
    internal class Program
    {
        // List<> - Generic collection
        //  Internally Dynamic Array - Grow/Shrink at Runtime
        //  Indexed-Based - Fast access
        //  Sequential Traversal - IEnumeration (foreach loop) 
        //  Record filtering - Where()
        static void Main1(string[] args)
        {
            List<int> nums = new List<int>();
            nums.Add(11);
            nums.Add(22);
            nums.Add(33);
            //nums.Add("44"); // Compiler Error
            nums.Add(55);
            nums.Add(66);
            nums.Add(77);
            for (int i = 0; i < nums.Count; i++)
                Console.WriteLine($"nums[{i}] = " + nums[i]);
            // foreach loop internally use Enumerator
            //  while using Enumerator, if any element is modified,
            //      it will cause exception: InvalidOperationException
            foreach(int num in nums)
            {
                Console.WriteLine("num : " + num);
                // delete 22
                //if (num == 22)
                //    nums.Remove(num);
            }
            // Option1 -- delete while traversal -- traverse over a snapshot.
            //      nums.ToList() creates a copy/snapshot of the list
            foreach (int num in nums.ToList())
            {
                Console.WriteLine("num : " + num);
                // delete 22
                if (num == 22)
                    nums.Remove(num); // deleting from nums (original collection) -- allowed
            }
            Console.WriteLine("nums Count = " + nums.Count);
            // Option2 -- delete while traversal using indexes -- no Enumerator is used.

            // Traversal using Enumerator -- internals of foreach loop
            IEnumerator<int> en = nums.GetEnumerator();
            while(en.MoveNext())
            {
                int ele = en.Current;
                Console.WriteLine("Enumerated Elem: " + ele);
            }

            nums.ForEach((n) => Console.WriteLine("ForEach -- " + n));

            IEnumerable<int> evenNums = nums.Where((n) => n % 2 == 0);
            foreach(int even in evenNums)
                Console.WriteLine("Even -- " + even);
        }

        // List<> - of objects
        //  Removal during traversal cause InvalidOperationException
        //      - option 1: traverse over a snapshot list.ToList()
        //      - option 2: index based traversal to RemoveAt() index
        class Person:IEquatable<Person>
        {
            public int Age { get; set; }
            public string Name { get; set; }
            public string Address { get; set; }
            public override string ToString()
            {
                return $"Name={this.Name}, Age={this.Age}, Addr: {this.Address}";
            }
            public bool Equals(Person obj)
            {
                if(obj == null) 
                    return false;
                return this.Name == obj.Name;
            }
        }
        static void Main(string[] args)
        {
            List<Person> list = new List<Person>()
            {
                new Person() { Age = 65, Name="James", Address="London" },
                new Person() { Age = 87, Name="Superman", Address="Crypton" },
                new Person() { Age = 45, Name="Batman", Address="Gothom" },
            };
            list.Add(new Person() { Age = 40, Name = "Ironman", Address = "US" });
            foreach (Person p in list)
                Console.WriteLine("Person: " + p);

            Console.Write("Enter Name: ");
            string name = Console.ReadLine();
            Person pr = new Person() { Name = name };
            if(list.Contains(pr))
                Console.WriteLine("Person Found");
            else
                Console.WriteLine("Person Not Found");
            // Contains() or similar searching methods internally calls Equals() on each elem
            //  until at least one element is found (or list is completed).
            // Method1 -- Write Equals() method
            //   Override Equals() from Object class -- Same as Java
            //   Limitation: Not type safe (arg is Object type).
            // Method2 -- Write Equals() method
            //   Implement IEquatable interface
            //   Advantage: Equals() method is type-safe.
        }


        // HashSet<> keeps unique elements only.
        //  It maintains the order of insertion.
        static void Main5(string[] args)
        {
            HashSet<int> nums = new HashSet<int>();
            nums.Add(30);
            nums.Add(60);
            nums.Add(20);
            nums.Add(40);
            nums.Add(10);
            nums.Add(20); // If element already present, it is skipped.
            Console.WriteLine("Num of Elements: " + nums.Count);
            foreach (int num in nums)
            {
                Console.WriteLine("HashSet Elem: " + num);
            }
        }

        // Stack<> - LIFO -- O(1) time complexity
        //      - Push() and Pop() operations
        static void Main3(string[] args)
        {
            Stack<int> s = new Stack<int>();
            s.Push(10);
            s.Push(20);
            s.Push(30);
            s.Push(40);
            Console.WriteLine("Top most Element: " + s.Peek());
            while(s.Count > 0)
            {
                int ele = s.Pop();
                Console.WriteLine("Popped Element: " + ele);
            }
        }
        // Queue<> -- FIFO -- O(1) time complexity
        //      - Enqueue() and Dequeue() operations
        static void Main4(string[] args)
        {
            Queue<int> s = new Queue<int>();
            s.Enqueue(10);
            s.Enqueue(20);
            s.Enqueue(30);
            s.Enqueue(40);
            Console.WriteLine("Top most Element: " + s.Peek()); // 10
            while (s.Count > 0)
            {
                int ele = s.Dequeue();
                Console.WriteLine("Popped Element: " + ele);
            }
        }
        // Dictionary<> - Key-Value pairs for Faster searching
        //      - Add elements using Add() and indexer
        //      - Find by key using indexer -- KeyNotFoundException
        //      - Find by key using TryGetValue()
        //      - Remove() by Key
        //      - Traverse all KeyValuePair<> in dictionary
        static void Main7(string[] args)
        {
            // Map -- Name (string) and Mobile (string) Numbers
            Dictionary<string, string> map = new Dictionary<string, string>();
            map.Add("Nitin", "9881208115");
            map.Add("Nilesh", "9527331338");
            map.Add("Prashant", "9881208114");

            foreach(KeyValuePair<string,string> pair in map)
            {
                Console.WriteLine(pair.Key + " --> " + pair.Value);
            }

            //map.Add("Nitin", "9881208116"); // ArgumentException: An item with the same key has already been added
            string name = "Nilesh1";
            string result;
            if(map.TryGetValue(name, out result))
                Console.WriteLine($"Mobile of {name} = {result}");
            else
                Console.WriteLine("Mobile Not Found");
            string mobile = map[name];
            // if key is found, the value will be returned.
            // if key is not found, the exception is thrown KeyNotFoundException
            Console.WriteLine($"Mobile of {name} = {mobile}");
        }

        // LinkedList<> preferred for sequential traversal and
        //      - Add/Delete from both sides, frequent add/remove in middle.
        // Internally it is Doubly Linked List
        // This can also be used as "Dequeue" -- Double ended queue
        //      - Add/Delete at both ends is efficient -- O(1)
        static void Main2(string[] args)
        {

            LinkedList<string> names = new LinkedList<string>();
            names.AddLast("Steve");
            names.AddLast("Elon");
            names.AddLast("Sundar");
            names.AddLast("Bill");
            names.AddFirst("Elon"); // duplicates are allowed.
            foreach(string name in names)
                Console.WriteLine(name);

            // names[2] -- random access / indexer is not supported
        }

        // ImmutableList.Create() to build non-modifiable lists
        //      - Any changes creates a new list
        static void Main6(string[] args)
        {
            ImmutableList<string> colors = ImmutableList.Create("Red", "Green", "Blue");
            ImmutableList<string> newColors = colors.Add("Black");
            foreach (string color in colors)
                Console.WriteLine("Colors: " + color);
            Console.WriteLine();
            foreach (string color in newColors)
                Console.WriteLine("NewColors: " + color);
        }
    }
}
