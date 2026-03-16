namespace _03_DataTypes
{
    internal class Program
    {
        static void Main1(string[] args)
        {
            string str = "123";
            
            #region Type Conversion using Parse()
            // Convert string to int using Parse().
            // System.FormatException if string is not valid.
            int num1 = int.Parse(str);
            Console.WriteLine($"num1 = {num1}");
            #endregion

            #region Type Conversion using Convert class
            // Convert string to int using Convert class.
            // System.FormatException if string is not valid.
            int num2 = Convert.ToInt32(str);
            Console.WriteLine($"num2 = {num2}");
            #endregion
        }

        static void Main2(string[] args)
        {
            int num1 = 22, num2 = 7;
            double result1 = num1 / num2;
            // int divided by int -- yields int
            Console.WriteLine($"Result : {result1}");
            float result2 = (float)((double)num1 / num2);
            // double divided by int -- yields double
            //   double / int --> double / double
            //  internally int is promoted to double
            // when double is assigned to float -- by default : Error
            //  data type is not auto demoted.
            //  need explicit casting for that.
            Console.WriteLine($"Result : {result2}");
        }

        static void Main(string[] args)
        {
            unchecked // default behavior
            {
                // short type range -- -32768 to +32767
                short num1 = 32767;
                num1++; // type overflow
                        // accidental overflow may produce in wrong results
                        // overflow will change the sign (roll over)
                Console.WriteLine($"num1 = {num1}");
            }
            checked
            {
                // short type range -- -32768 to +32767
                short num2 = 32767;
                num2++; // type overflow
                        // overflow is detected at runtime and will
                        //  raise OverflowExcpetion.
                Console.WriteLine($"num1 = {num2}");
            }
        }
    }
}
