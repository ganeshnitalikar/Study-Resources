namespace _04_StructEnum
{
    // struct in C# -- for lightweight user defined types
    //  struct is value type -- local vars created on stack
    struct Point
    {
        int _x; // default access modifier for fields = private
        int _y; // default access modifier for fields = private
        public Point()
        {
            Console.WriteLine("Point() ctor called.");
        }
        public int X { 
            get { return _x; } 
            set { _x = value; } 
        }
        public int Y
        {
            get { return _y; }
            set { _y = value; }
        }
        public void Display()
        {
            Console.WriteLine($"pt=({this._x},{this.Y})");
            // the methods can access, fields or properties
        }
        //~Point() // Destructors not allowed in struct (only for class)
        //{
        //}
    }

    class Person
    {
        private int _age;
        public int Age
        {
            get { return _age; }
            set
            {
                if (value < 0 || value > 100)
                    throw new Exception("Invalid Age");
                _age = value;
            }
        }
        // auto-implemented properties (since C# 3.0)
        //  auto creates a hidden field
        //  + creates oneliner getters/setters (no validation)
        public string Name
        {
            get;
            set;
        }
        public void Display()
        {
            Console.WriteLine($"Person: Name={this.Name}, Age={this.Age}");
        }
    }

    // enums are readable constants -- can be used in switch case
    // internally stored as "int" -- default type can be changed using inheritance.
    //  e.g. enum Weekday:short { ... }
    // enum ordinal nums start with 0
    //  Monday=0, Tuesday=1, Wednesday=2, Thursday=3, Friday=4, Saturday=5, Sunday=6
    enum Weekday
    {
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
    }
    enum Color
    {
        Red=4, Green, Blue=2, Yellow, Black, White=-3, Purple
    }
    enum Menu
    {
        Exit, Add, Subtract, Multiply, Divide
    }
    internal class Program
    {
        static void Main1(string[] args)
        {
            #region Struct Properties, Objects & Object Initializer
            // local vars must be initialized before use
            //Point pt;
            //pt.Display(); // Error: pt is not initialized

            // initialized with default values (default ctor)
            Point pt1 = new Point();
            // struct is value type.
            //  local vars of value types gets memory on stack.
            //  pt1 memory is alloced on stack -- in spite of new operator
            pt1.Display();
            // initialized later using properties
            Point pt2 = new Point();
            pt2.X = 10;
            pt2.Y = 20;
            pt2.Display();
            // initialize using Object Initializer
            //  internally first param less ctor / default ctor is called
            //  then properties setters are executed
            Point pt3 = new Point() { X = 15, Y = 30 };
            pt3.Display();
            #endregion

            #region Collection Object Initializer
            // Initialize collection using Object Initializer
            List<string> courses = new List<string>() { "DAC", "DMC", "DESD" };
            foreach (string course in courses)
                Console.WriteLine(course);
            #endregion

            #region Class Objects and Object Initializers
            // class is reference type
            //  memory is allocated on heap -- using new operator.
            //  "pr1" ref is local -- created on stack
            Person pr1 = new Person() { Name = "John", Age = 5 };
            pr1.Display();
            #endregion
        }
        static void Main(string[] args)
        {
            #region Weekday enum (Simple Example)
            Weekday d1 = new Weekday(); // default const at ordinal 0
            Console.WriteLine($"d1 = {d1}, ordinal = {(int)d1}");
            Weekday d2 = Weekday.Wednesday;
            Console.WriteLine($"d2 = {d2}, ordinal = {(int)d2}");
            Weekday d3 = (Weekday)6; // int to enum conversion -- explicit casting
            Console.WriteLine($"d3 = {d3}, ordinal = {(int)d3}");
            Weekday d4 = (Weekday)10; // if no enum const, label is 10 only.`
            Console.WriteLine($"d4 = {d4}, ordinal = {(int)d4}");
            #endregion
            
            #region Color enum (Advanced Example - Duplicate values/Negative values)
            Color c1 = new Color();
            Console.WriteLine($"c1 = {c1} -- ordinal = {(int)c1}"); // 0, 0
            Color c2 = Color.Black;
            Console.WriteLine($"c2 = {c2} -- ordinal = {(int)c2}"); // Red, 4
            // Red has same value as of Black. In such case the first (left-most) label considered
            Color c3 = Color.Purple;
            Console.WriteLine($"c3 = {c3} -- ordinal = {(int)c3}"); // Purple, -2
            #endregion

            #region How to use Enums practically
            Array menuValues = Enum.GetValues(typeof(Menu));
            foreach(Menu m in menuValues)
                Console.WriteLine((int)m + ". " + m);
            Console.WriteLine("Enter choice: ");
            int choice = Convert.ToInt32(Console.ReadLine());
            Menu option = (Menu)choice;
            switch(option)
            {
                case Menu.Add:
                    Console.WriteLine("Add");
                    break;
                case Menu.Subtract:
                    Console.WriteLine("Subtract");
                    break;
                default:
                    Console.WriteLine("Unknown");
                    break;
            }
            #endregion
        }
    }
}
