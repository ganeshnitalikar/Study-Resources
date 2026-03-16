
using Microsoft.Data.SqlClient;

namespace _00DemoADO
{
    internal class Program
    {
        static void Main(string[] args)
        {
            EmpDBContext dbObject = new EmpDBContext();

            #region Select Emp
            List<Emp> emps = dbObject.GetData();

            foreach (var item in emps)
            {
                Console.WriteLine(item.ToString());
            }
            #endregion

            #region Add Emp

            //Emp emp = new Emp();

            //Console.WriteLine("Enter Name");
            //emp.Name = Console.ReadLine();

            //Console.WriteLine("Enter Address");
            //emp.Address = Console.ReadLine();

            //int rowsAffected = dbObject.Add(emp);
            //Console.WriteLine("{0} rows affected", rowsAffected);

            #endregion

            #region Update Emp

            //Console.WriteLine("Enter No of Emp to Update:");

            //Emp emp = new Emp();
            //emp.No = Convert.ToInt32(Console.ReadLine());

            //Console.WriteLine("Enter New Name");
            //emp.Name = Console.ReadLine();

            //Console.WriteLine("Enter New Address");
            //emp.Address = Console.ReadLine();

            //int rowsAffected = dbObject.Update(emp);
            //Console.WriteLine("{0} rows affected", rowsAffected);

            #endregion

            #region Remove Emp

            //Console.WriteLine("Enter No of Emp to Remove:");

            //int no = Convert.ToInt32(Console.ReadLine());

            //int rowsAffected = dbObject.Remove(no);
            //Console.WriteLine("{0} rows affected", rowsAffected);

            #endregion

            Console.ReadLine();

        }

        
    }

    public interface IDBContext<T>
    {
        List<T> GetData();
        int Add(T obj);
        int Update(T obj);
        int Remove(int No);
    }

    public class EmpDBContext : IDBContext<Emp>
    {
        public List<Emp> GetData()
        {
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True";

            SqlConnection connection = new SqlConnection(connectionString);
            connection.Open();

            SqlCommand command = new SqlCommand("select * from Emp", connection);
            SqlDataReader reader = command.ExecuteReader();

            List<Emp> emps = new List<Emp>();

            while (reader.Read())
            {
                Emp emp = new Emp();
                emp.No = Convert.ToInt32(reader["No"]);
                emp.Name = reader["Name"].ToString();
                emp.Address = reader["Address"].ToString();

                emps.Add(emp);
            }

            connection.Close();

            return emps;
        }
        public int Add(Emp emp)
        {
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True";

            SqlConnection connection = new SqlConnection(connectionString);
            connection.Open();

            string queryFormat = 
                "insert into Emp(Name,Address) values('{0}', '{1}')";

            string query = string.Format(queryFormat,emp.Name, emp.Address);

            SqlCommand command = new SqlCommand(query, connection);
            int rowsAffected = command.ExecuteNonQuery();
            connection.Close();

            return rowsAffected;
        }
        public int Update(Emp emp)
        {
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True";

            SqlConnection connection = new SqlConnection(connectionString);
            connection.Open();

            string queryFormat =
                "update Emp set Name = '{1}', Address = '{2}' where No = {0}";

            string query = string.Format(queryFormat, emp.No, emp.Name, emp.Address);

            SqlCommand command = new SqlCommand(query, connection);
            int rowsAffected = command.ExecuteNonQuery();
            connection.Close();

            return rowsAffected;
        }
        public int Remove(int No)
        {
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True";

            SqlConnection connection = new SqlConnection(connectionString);
            connection.Open();

            string queryFormat =
                "delete from Emp where No = {0}";

            string query = string.Format(queryFormat, No);

            SqlCommand command = new SqlCommand(query, connection);
            int rowsAffected = command.ExecuteNonQuery();
            connection.Close();

            return rowsAffected;
        }
    }

    public class DepartmentDbContext : IDBContext<Department>
    {
        public int Add(Department obj)
        {
            throw new NotImplementedException();
        }

        public List<Department> GetData()
        {
            throw new NotImplementedException();
        }

        public int Remove(int No)
        {
            throw new NotImplementedException();
        }

        public int Update(Department obj)
        {
            throw new NotImplementedException();
        }
    }

    public class ProductDBContext : IDBContext<Product>
    {
        public int Add(Product obj)
        {
            throw new NotImplementedException();
        }

        public List<Product> GetData()
        {
            throw new NotImplementedException();
        }

        public int Remove(int No)
        {
            throw new NotImplementedException();
        }

        public int Update(Product obj)
        {
            throw new NotImplementedException();
        }
    }

    public class Product
    {

    }
    
    public class Department
    {

    }



    public class Emp
    {
        private int _No;
        private string _Name;
        private string _Address;

        public string Address
        {
            get { return _Address; }
            set { _Address = value; }
        }

        public string Name
        {
            get { return _Name; }
            set { _Name = value; }
        }

        public int No
        {
            get { return _No; }
            set { _No = value; }
        }

        public override string ToString()
        {
            return string.Format("No = {0}, Name = {1}, Address = {2}", No, Name, Address);
        }

    }

   
}
