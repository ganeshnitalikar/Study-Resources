using Microsoft.EntityFrameworkCore;
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using DemoMVCEF.ValidationAttributes;
namespace DemoMVCEF.Models
{
    [Table("Emp")]
    public class Emp
    {
        [Column("No", TypeName = "int")]
        [Key]
        //[Range(18,60, ErrorMessage = "Age is invalid!")]
        public int No { get; set; }

        [Column("Name", TypeName = "varchar")]
        [StringLength(50)]
        [Required(ErrorMessage = "Name can't be empty!")]
        [SBValidation(ErrorMessage = "Name can not contain 1234!")]
        public string Name { get; set; }

        [Column("Address", TypeName = "varchar")]
        [StringLength(50)]
        [Required(ErrorMessage = "Address can't be empty!")]
        //[EmailAddress(ErrorMessage = "EMail is invalid!")]
        //[RegularExpression("SOME PATTERN HERE", ErrorMessage = "Pattern is incorrect")]
        public string Address { get; set; }
    }

    [Table("Trainer")]
    public class Trainer
    {
        [Column("TID", TypeName = "int")]
        [Key]
        public int TID { get; set; }

        [Column("TName", TypeName = "varchar")]
        [StringLength(50)]
        public string TName { get; set; }

        public List<Subject> Subjects { get; set; }
    }

    [Table("Subject")]
    public class Subject
    {
        [Column("SID", TypeName = "int")]
        [Key]
        public int SID { get; set; }

        [Column("SName", TypeName = "varchar")]
        [StringLength(50)]
        public string SName { get; set; }

        public List<Trainer> Trainers { get; set; }
    }
    
    public class CrimeMasterGoGoDBContext: DbContext
    {
        public DbSet<Emp> Emps { get; set; }
        public DbSet<Trainer> Trainers { get; set; }
        public DbSet<Subject> Subjects { get; set; }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseSqlServer("Data Source=(LocalDB)\\MSSQLLocalDB;Initial Catalog=CrimeMasterGoGo;Integrated Security=True;");
        }
    }
}





