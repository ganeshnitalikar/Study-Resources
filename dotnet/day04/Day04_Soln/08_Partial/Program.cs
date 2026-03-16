namespace _08_Partial
{
    partial class MyClass
    {
        int x = 10;
        public partial void Method();
    }
    partial class MyClass
    {
        public void Display()
        {
            this.Method(); // if defn not written this call will be ignored.
                // irrespective of access modifier
            Console.WriteLine("x = " + this.x);
        }
        public partial void Method()
        {
            Console.WriteLine("Partial Method.");
        }
        // if method has access specifier, then implementation is mandatory.
        //      it cannot be deferred.
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            MyClass c = new MyClass();
            c.Display();
            c.Method(); // allowed to call when method has proper access specifier
        }
    }
}
