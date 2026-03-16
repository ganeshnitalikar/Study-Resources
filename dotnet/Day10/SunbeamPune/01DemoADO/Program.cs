using Microsoft.Data.SqlClient;
using System.Data;
namespace _01DemoADO
{
    internal class Program
    {
        static void Main(string[] args)
        {
            #region DS Demo 1
            //DataTable table1 = new DataTable("Emp");

            //DataColumn column1 = new DataColumn("No", typeof(int));
            //DataColumn column2 = new DataColumn("Name", typeof(string));
            //DataColumn column3 = new DataColumn("Address", typeof(string));

            //table1.Columns.Add(column1);
            //table1.Columns.Add(column2);
            //table1.Columns.Add(column3);

            //table1.PrimaryKey = new DataColumn[] { column1 };

            //DataRow row1 = table1.NewRow();
            //row1["No"] = 1;
            //row1["Name"] = "Mahesh";
            //row1["Address"] = "Nagar";


            //DataRow row2 = table1.NewRow();
            //row2["No"] = 2;
            //row2["Name"] = "Nilesh";
            //row2["Address"] = "Pune";

            //DataRow row3 = table1.NewRow();
            //row3["No"] = 3; //No null , No Duplicate 
            //row3["Name"] = "Chetan";
            //row3["Address"] = "Chennai";


            //table1.Rows.Add(row1);   
            //table1.Rows.Add(row2);
            //table1.Rows.Add(row3);



            //DataSet dataSet = new DataSet();    
            //dataSet.Tables.Add(table1);

            //dataSet.WriteXml("D:\\SBPune\\SunbeamPune\\data.xml");
            //dataSet.WriteXmlSchema("D:\\SBPune\\SunbeamPune\\dataschema.xml");
            #endregion

            #region DS Demo 2

            //DataSet dataSet = new DataSet();
            //dataSet.ReadXmlSchema("D:\\SBPune\\SunbeamPune\\dataschema.xml");
            //dataSet.ReadXml("D:\\SBPune\\SunbeamPune\\data.xml");

            #endregion

            #region DS Demo 3

            //DataTable table1 = new DataTable("Emp");

            //DataColumn column1 = new DataColumn("No", typeof(int));
            //DataColumn column2 = new DataColumn("Name", typeof(string));
            //DataColumn column3 = new DataColumn("Address", typeof(string));

            //table1.Columns.Add(column1);
            //table1.Columns.Add(column2);
            //table1.Columns.Add(column3);

            //table1.PrimaryKey = new DataColumn[] { column1 };


            //string connectiontring = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True;";
            //SqlConnection connection = new SqlConnection(connectiontring);
            //connection.Open();

            //SqlCommand command = new SqlCommand("select * from Emp", connection);
            //SqlDataReader reader = command.ExecuteReader();

            //while (reader.Read())
            //{
            //    DataRow row = table1.NewRow();
            //    row["No"] = Convert.ToInt32(reader["No"]);
            //    row["Name"] = reader["Name"].ToString();
            //    row["Address"] = reader["Address"].ToString();

            //    table1.Rows.Add(row);   
            //}

            //connection.Close();

            //DataSet dataSet = new DataSet();
            //dataSet.Tables.Add(table1);

            //dataSet.WriteXml("D:\\SBPune\\SunbeamPune\\data1.xml");
            //dataSet.WriteXmlSchema("D:\\SBPune\\SunbeamPune\\dataschema1.xml");
            #endregion

            #region DS Demo 4
            //string connectiontring = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True;";
            //SqlConnection connection = new SqlConnection(connectiontring);

            //DataSet dataSet = new DataSet();
            //SqlDataAdapter adapter = 
            //    new SqlDataAdapter("select * from Emp",connection);
            //adapter.Fill(dataSet, "Emp");

            #endregion

            #region DS Demo 5
            //string connectiontring = "Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=GoGoMaster;Integrated Security=True;";

            //SqlConnection connection = new SqlConnection(connectiontring);

            //DataSet dataSet = new DataSet();
            //SqlDataAdapter adapter =
            //    new SqlDataAdapter("select * from Emp", connection);

            //adapter.MissingSchemaAction = MissingSchemaAction.AddWithKey;

            //SqlCommandBuilder builder = new SqlCommandBuilder(adapter);
            //adapter.Fill(dataSet, "Emp");

            ////DataRow row = dataSet.Tables["Emp"].NewRow();
            //////row["No"] = 5;
            ////row["Name"] = "Ameer";
            ////row["Address"] = "Mohali";
            ////dataSet.Tables["Emp"].Rows.Add(row);



            ////DataRow row = dataSet.Tables["Emp"].Rows.Find(5);
            ////row["Name"] = "sameer";
            ////row["Address"] = "punji";
            
            ////adapter.Update(dataSet, "Emp");


            #endregion
        }
    }
}






