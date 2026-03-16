using System.Reflection;
using _01DemoAttributesLib;


namespace _03DemoORM
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Console.WriteLine("Enter POCO Library Path:");
            string path = Console.ReadLine();

            Assembly assembly = Assembly.LoadFrom(path);

            Type[] allTypes = assembly.GetTypes();
            string query = "";

            foreach (Type type in allTypes)
            {
                //Console.WriteLine(type.FullName);

                var allAttributesOnType = type.GetCustomAttributes();

                foreach (var attribute in allAttributesOnType)
                {
                    if (attribute is Table)
                    {
                        Table table = (Table)attribute;
                        query = query + "create table " + table.Name;
                        //Console.WriteLine(query);
                        break;
                    }
                }

                var properties = type.GetProperties();

                query = query + " ( ";

                foreach (var property in properties)
                {
                    var propertyAttributes = property.GetCustomAttributes();

                    foreach (var propertyAttribute in propertyAttributes)
                    {
                        if (propertyAttribute is Column)
                        {
                            Column column = (Column)propertyAttribute;
                            query = query + column.ColumnName + " ";
                            query = query + column.ColumnType + ",";
                            break;
                        }
                    }
                }

                query = query.TrimEnd(',');
                query = query + " );";
            }

            Console.WriteLine(query);
            Console.WriteLine(  );
            Console.ReadLine();
        }
    }
}
