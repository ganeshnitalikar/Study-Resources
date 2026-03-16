namespace _07_Inheritance
{
    class Person
    {
        public string Name { get; set; }
        public int Age { get; set; }
        public Person()
        {
            this.Name = "";
            this.Age = 0;
        }
        public Person(string name, int age)
        {
            this.Name = name;
            this.Age = age;
        }
        public void DisplayPerson()
        {
            Console.WriteLine($"Person: Name={this.Name}, Age={this.Age}");
        }
    }
    class Emp : Person
    {
        private int Id { get; set; }
        private double Salary { get; set; }
        public Emp()
        {
            this.Id = 0;
            this.Salary = 0;
        }
        public Emp(string name, int age, int id, double salary)
            :base(name, age) // constructor initializer list
        {
            this.Id = id;
            this.Salary = salary;
        }
        public void DisplayEmp()
        {
            base.DisplayPerson();
            Console.WriteLine($"Emp: Id={this.Id}, Salary={this.Salary}");
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            Person p1 = new Person("P1", 20);
            p1.DisplayPerson();
            Emp e1 = new Emp("E1", 22, 1, 30000.0);
            e1.DisplayPerson(); // every Emp is a Person
                // all members of Person are inherited to Emp
            e1.DisplayEmp();
            Person p2 = new Emp("E2", 24, 2, 40000.0); // upcasting
            p2.DisplayPerson();
            //p2.DisplayEmp(); // Compiler error
            if (p2 is Emp)
            {
                Emp e2 = (Emp)p2;
                e2.DisplayEmp();
            }
            Emp e3 = p2 as Emp;
            if(e3 != null)
                e3.DisplayEmp();
        }
    }
}
