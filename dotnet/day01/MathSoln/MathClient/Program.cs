using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using MathLib;

namespace MathClient
{
    internal class Program
    {
        static void Main(string[] args)
        {
            // First add MathLib ref to MathClient project
            // Then follow any one option below.

            // Option1 -- NamespaceName.ClassName
            //MathLib.MyMath obj = new MathLib.MyMath();
            //int result = obj.Add(22, 7);

            // Option2 -- using Namespace on top and then
            //  directly use the classname
            MyMath obj = new MyMath();
            int num1 = 22, num2 = 7, result;
            result = obj.Add(num1, num2);
            Console.WriteLine("Result: " + result);
            Console.ReadLine();
        }
    }
}
