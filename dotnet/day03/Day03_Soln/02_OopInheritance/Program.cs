// Emp Hierarchy implementation
//  Emp class -- abstract
//      - Id, Salary
//      - CalcIncome() -- virtual
//      - DoWork() -- abstract
//  Labor class
//      - _hours, _rate
//      - Properties -- Salary = Hours * Rate
//      - DoWork() -- Physical Work -- override
//  Manager class
//      - Bonus
//      - CalcIncome() = Salary + Bonus -- override sealed
//          - Fixed for all Managers
//      - DoWork() -- Management Work -- override
//  SalesManager class
//      - CalcIncome() -- Error
//      - DoWork() -- Not required ?
//  HRManager class
//      - DoWork() -- Not required ?
//  Salesman class
//      - Commission
//      - CalcIncome() -- Salary + Commission -- override
//      - DoWork() -- Sales Work -- override
//  Clerk class -- sealed
//      - No grading/classification for Clerk
//      - DoWork() -- Clerical Work -- override
//  EmpUtil class -- static
//      - CalcTotalExpenses(Emp[] emps) -- static
//  

namespace _02_OopInheritance
{
    abstract class Emp
    {
        public int Id { get; set; }
        public double Salary { get; set; }
        public virtual double CalcIncome() { return Salary; }
        public abstract void DoWork();
        // abstract method must be overridden in derived class.
        // if class has at least one abstract method, then class must be abstract class.
    
        // implement common logic as static method.
        // call it from main -- total = Emp.CalcTotalExpenses(empArray);
        /*
        public static double CalcTotalExpenses(Emp[] emps)
        {
            // Calculate their total salary
            double total = 0.0;
            foreach (Emp emp in emps)
                total += emp.CalcIncome();
            return total;
        }
        */
    }

    // separate utility class for all emp mgmt utilities
    // C# static class -- all members must be static -- helper/utility class
    // cannot create object of such class.
    static class EmpUtil
    {
        // in Main() -- total = EmpUtil.CalcTotalExpenses(empArray);
        public static double CalcTotalExpenses(Emp[] emps)
        {
            // Calculate their total salary
            double total = 0.0;
            foreach (Emp emp in emps)
                total += emp.CalcIncome();
            return total;
        }
        // ... write all other utility static methods here
    }
    class Labor : Emp
    {
        private int _hours;
        private double _rate;
        public int Hours
        {
            get { return _hours; }
            set
            {
                _hours = value;
                this.Salary = this.Hours * this.Rate;
            }
        }
        public double Rate
        {
            get { return _rate; }
            set
            {
                _rate = value;
                this.Salary = this.Hours * this.Rate;
            }
        }
        public override void DoWork()
        {
            Console.WriteLine("Labor: Physical Work.");
        }
    }
    class Manager : Emp
    {
        public double Bonus { get; set; }
        public override sealed double CalcIncome()
        {
            return this.Salary + this.Bonus;
        }
        public override void DoWork()
        {
            Console.WriteLine("Manager: Management Work.");
        }
    }

    class SalesManager : Manager
    {
        //public override double CalcIncome()
        //{
            //Error: cannot override sealed method of base class
        //}

        // may override DoWork()
    }
    class HRManager : Manager
    {
        // may override DoWork()
    }

    class Salesman : Emp
    {
        public double Commission { get; set; }
        public override double CalcIncome()
        {
            return this.Salary + this.Commission;
        }
        public override void DoWork()
        {
            Console.WriteLine("Salesman: Sales Work.");
        }
    }

    sealed class Clerk : Emp
    {
        // ...
        public override void DoWork()
        {
            Console.WriteLine("Clerk: Clerical Work.");
        }
    }

    // Error: cannot inherit from sealed class
    //class IntelligentClerk : Clerk
    //{
    //}

    // Error: Multiple class inheritance is not supported in C#.
    // class SpecialManager : HRManager, SalesManager
    //{
    //}
    internal class Program
    {
        static void Main(string[] args)
        {
            //Emp emp = new Emp(); // Error: cannot create object of abstract class
            // Create 5 Emps of different type
            //Emp[] emps = new Emp[5];
            Emp[] emps = new Emp[] // Array Initializer
            {
                new Manager() { Id=1, Salary=10000.0, Bonus=2000.0},
                new Clerk() { Id=2, Salary=3000.0},
                new Salesman() { Id=3, Salary=4000.0, Commission=1000.0},
                new HRManager() { Id=4, Salary=9000.0, Bonus=1000.0},
                new Labor() { Id=5, Hours=100, Rate=20.0}
            };
           
            double total = EmpUtil.CalcTotalExpenses(emps);
            Console.WriteLine("Total Income of All Emps: " + total);
        }
    }
}










