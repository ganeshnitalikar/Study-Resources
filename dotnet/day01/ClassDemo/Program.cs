using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Remoting.Metadata.W3cXsd2001;
using System.Text;
using System.Threading.Tasks;

namespace ClassDemo
{
    class Person
    {
        // fields
        private int age;
        private string name;
        private string addr;
        // methods -- constructors
        public Person() //: Person(0, "", "") // C++ syntax
            :this(0, "", "") // C# constructor chaining syntax
        {
            //this(0, "", ""); // Java syntax
            //if field initialization is not done in constructor,
            // the fields are initialized to default values i.e. 0 or null.
            //  id = 0, name = null, addr = null
        }
        public Person(int age, string name, string addr)
        {
            this.age = age;
            this.name = name;
            this.addr = addr;
        }
        // facilitators
        public void DisplayPerson()
        {
            Console.WriteLine("Name: {0}, Age: {1}, Addr: {2}", 
                                this.name, this.age, this.addr);
        }
        public void AcceptPerson()
        {
            Console.Write("Enter Name: ");
            this.name = Console.ReadLine();
            Console.Write("Enter Address: ");
            this.addr = Console.ReadLine();
            Console.Write("Enter Age: ");
            string ageStr = Console.ReadLine();
            this.age = int.Parse(ageStr);   
        }
        // Inspectors - Getters
        public int GetAge()
        {
            return this.age;
        }
        // Mutators - Setters
        public void SetAge(int age)
        {
            if (age < 0 || age > 100)
                throw new Exception("Invalid Age");
            this.age = age; 
        }
        // Homework -- implement Getter/Setters for Name and Address
        // Properties
        public int Age
        {
            get
            {
                return this.age;
            }
            set // implicit arg -- "value"
            {
                if (value < 0 || value > 100)
                    throw new Exception("Invalid Age...");
                this.age = value;
            }
        }
        public string Name
        {
            get 
            {  
                return this.name; 
            }
            set
            {
                this.name = value;
            }
        }
        // Auto-implemented properties
        public int Weight
        {
            // internally creates a fields -- hidden
            get; // default -- return this.weight;
            set; // default -- this.weight = value;
        }
        ~Person()
        {
            Console.WriteLine("Person died.");
        }
    }

    internal class Program
    {
        static void Main(string[] args)
        {
            Person p1 = new Person(65, "James Bond", "London");
            p1.Age = 70; // calls property setter
            Console.WriteLine("p1 age = " + p1.Age); // calls property getter
            p1.DisplayPerson();
            Person p2 = new Person();
            //p2.SetAge(-12); // throw exception
            //p2.SetAge(12);
            p2.Age = -12;
            p2.DisplayPerson();
            Person p3 = new Person();
            p3.AcceptPerson();
            p3.DisplayPerson();

        }
    }
}
