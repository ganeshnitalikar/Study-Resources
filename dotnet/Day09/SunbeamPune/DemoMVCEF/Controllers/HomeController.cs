using DemoMVCEF.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.Filters;
using DemoMVCEF.Filters;
namespace DemoMVCEF.Controllers
{
   
    public class HomeController : BaseController
    {
        CrimeMasterGoGoDBContext dbContext = new CrimeMasterGoGoDBContext();

   
        public IActionResult Index()
        {
            List<Emp> emps = dbContext.Emps.ToList();
            return View(emps);
        }

        public IActionResult Create()
        {
            return View();
        }

        public IActionResult AfterCreate(Emp emp)
        {
            dbContext.Emps.Add(emp);
            dbContext.SaveChanges();
            return Redirect("/Home/Index");
        }

        public IActionResult Edit(int id)
        {
            Emp emp = dbContext.Emps.Find(id);
            return View(emp);
        }
        public IActionResult AfterEdit(Emp emp)
        {
            Emp empToBeUpdated = dbContext.Emps.Find(emp.No);
            empToBeUpdated.Name = emp.Name;
            empToBeUpdated.Address = emp.Address;

            dbContext.SaveChanges();
            return Redirect("/Home/Index");
        }

        public IActionResult Delete(int id)
        {
            Emp empToBeRemoved = dbContext.Emps.Find(id);
            dbContext.Emps.Remove(empToBeRemoved);
            dbContext.SaveChanges();    

            return Redirect("/Home/Index");
        }

    }

}
