// 1-D arrays
//      - Initialization & Display
//      - Uninitialized Array elements defaults to zero
//      - Sorting Array

// 2-D arrays
//      - int[,] mat = new int[3, 3]

// Jagged arrays
//      - int[][] mat = new int[3][];

// params keyword
//      - Sum all numbers passed to a function

// object[] array - Flexible for all types
//      - Need downcasting to access elements

namespace _05_Arrays
{
    internal class Program
    {
        // 1-D array
        static void Main1(string[] args)
        {
            // if array is initialized at declaration, new keyword is optional.
            //int[] arr1 = new int[5] { 1, 2, 3, 4, 5 };
            int[] arr1 = { 1, 2, 3, 4, 5 };
            Console.WriteLine("arr1 Size: " + arr1.Length);
            foreach(int i in arr1)
                Console.WriteLine("arr1 Element: " + i);
            for(int i=0; i<arr1.Length; i++)
                Console.WriteLine($"arr1[{i}] = " + arr1[i]);

            // uninitialized array -- will get default value
            //    default of respective value type e.g. 0, 0.0, false, ...
            //    default of reference type -- null  
            double[] arr2 = new double[3];
            foreach (double i in arr2)
                Console.WriteLine("arr2 Element: " + i);

            // sort array
            Console.WriteLine("Sorted Array: ");
            int[] arr3 = {7, 2, 5, 4, 3};
            Array.Sort(arr3, (x,y) => y - x);
            foreach (double i in arr3)
                Console.WriteLine("arr3 Element: " + i);
        }

        // 1-D array of reference type
        static void Main2(string[] args)
        {
            string[] arr1 = new string[3];
            // uninitialized references are null
            foreach(string s in arr1)
                Console.WriteLine("arr1 elem: " + s);
        }

        static void Main3(string[] args)
        {
            // 2-D array in C#
            // Each row must have same number of columns
            int[,] mat = new int[3, 3] {
                {11, 22, 33 },
                {44, 55, 66 },
                {77, 88, 99 }
            };
            for(int i=0; i<3; i++)
            {
                for (int j = 0; j < 3; j++)
                    Console.Write(mat[i, j] + "\t");
                Console.WriteLine();
            }
        }
        // C# -- jagged array
        static void Main4(string[] args)
        {
            int[][] mat = new int[3][];
            mat[0] = new int[] { 1, 2, 3, 4 };
            mat[1] = new int[] { 5, 6 };
            mat[2] = new int[] { 7, 8, 9 };
            for(int i=0; i<mat.Length; i++)
            {
                for(int j=0; j<mat[i].Length; j++)
                    Console.Write(mat[i][j] + "\t");
                Console.WriteLine();
            }
        }

        static void Main5(string[] args)
        {
            // variable arg method
            int AddAll(params int[] nums)
            {
                int total = 0;
                foreach(int num in nums)
                    total += num;
                return total;
            }
            Console.WriteLine("Addition of 3 Nums: " + AddAll(1, 2, 3));
            Console.WriteLine("Addition of 2 Nums: " + AddAll(11, 22));
        }

        static void Main(string[] args)
        {
            // array of mixed types
            object[] arr = { 3, 2.2, true, "DAC", DateTime.Now };
            foreach (object ele in arr)
            {
                // if element is string, convert to lower case and display
                if(ele is string)
                {
                    string str = (string)ele;
                    Console.WriteLine("str - " + str.ToLower());
                }
                // if element is int, double it and display
                else if(ele is int)
                {
                    int num = (int)ele;
                    Console.WriteLine("int - " + num * 2);
                }
                else
                    Console.WriteLine("Elem: " + ele);
            }
        }
    }
}
