namespace _01DemoOOP
{
    internal class Program
    {
        static void Main(string[] args)
        {
            ReportFactory factory = new ReportFactory();

            Console.WriteLine("1: PDF, 2: DOCX");
            int choice = Convert.ToInt32(Console.ReadLine());   
            Report report = factory.GetReport(choice);

            report.GenerateReport();
            Console.ReadLine();
        }
      
    }

    public class ReportFactory
    {
        public Report GetReport(int choice)
        {
            if (choice == 1)
            {
                return new PDF();
            }
            else
            {
                return new DOCX();
            }
        }
    }

    public abstract class Report
    {
        protected abstract void Create();
        protected abstract void Parse();
        protected abstract void Validate();
        protected abstract void Save();

        public void GenerateReport()
        {
            Create();
            Parse();
            Validate();
            Save();
        }
    }

    public class PDF: Report
    {
        protected override void Create()
        {
            Console.WriteLine("PDF Created");
        }
        protected override void Parse()
        {
            Console.WriteLine("PDF Parsed");
        }
        protected override void Validate()
        {
            Console.WriteLine("PDF Validated");
        }
        protected override void Save()
        {
            Console.WriteLine("PDF Saved");
        }

      
    }

    public class DOCX: Report
    {
        protected override void Create()
        {
            Console.WriteLine("DOCX Created");
        }
        protected override void Parse()
        {
            Console.WriteLine("DOCX Parsed");
        }
        protected override void Validate()
        {
            Console.WriteLine("DOCX Validated");
        }
        protected override void Save()
        {
            Console.WriteLine("DOCX Saved");
        }

    }
}
