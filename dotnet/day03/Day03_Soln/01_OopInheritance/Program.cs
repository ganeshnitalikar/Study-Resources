// class Person
//      - Name, Age
//      - Display()
// class Student
//      - Roll, Marks
//      - Display()

// Concepts:
//  1. Object slicing
//  2. Method hiding -- new keyword
//  3. virtual function and override
//  4. Polymorphism

namespace _01_OopInheritance
{
    class Person
    {
        public string Name { get; set; }
        public int Age { get; set; }
        /*
        // by default method is not virtual
        public void Display() 
        {
            Console.WriteLine($"Person: Name={this.Name}, Age={this.Age}");
        }
        */
        // "virtual" method indicate that the method can be overridden
        //  in derived class, if derived class needs different/extended
        //  behavior
        public virtual void Display()
        {
            Console.WriteLine($"Person: Name={this.Name}, Age={this.Age}");
        }
    }
    class Student : Person
    {
        public int Roll { get; set; }
        public double Marks { get; set; }
        /*
        // this method is "new" method i.e. it is not related to base class
        //  method even though signature is same.
        // writing "new" is optional -- it is default behavior.
        //  recommended to write to improve readability
        public new void Display()
        {
            base.Display();
            Console.WriteLine($"Student: Roll={this.Roll}, Marks={this.Marks}");
        }
        */
        // "override" overrides method in derived class with same signature
        public override void Display()
        {
            base.Display();
            Console.WriteLine($"Student: Roll={this.Roll}, Marks={this.Marks}");
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            Person p1 = new Person() { Name = "James", Age = 65 };
            p1.Display();  // calls Person.Display(); 
            Student s1 = new Student() { Name = "Ironman", Age = 45, Roll = 1, Marks = 87.0 };
            s1.Display(); // calls Student.Display();
            Person p2 = new Student() { Name = "Batman", Age = 40, Roll = 2, Marks = 85.0 };
            p2.Display(); // calls Student.Display();
        }
    }
}
