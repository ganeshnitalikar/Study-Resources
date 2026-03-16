using Microsoft.Data.SqlClient;

namespace DemoMVC.Models
{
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

        public Emp Search(int no)
        {
            Emp empFound = (from emp in GetData()
                       where emp.No == no 
                       select emp).First();
            return empFound;
        }

        public int Add(Emp emp)
        {
            string connectionString = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True";

            SqlConnection connection = new SqlConnection(connectionString);
            connection.Open();

            string queryFormat =
                "insert into Emp(Name,Address) values('{0}', '{1}')";

            string query = string.Format(queryFormat, emp.Name, emp.Address);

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

}
