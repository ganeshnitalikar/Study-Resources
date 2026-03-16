using DemoMVCEF.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.Filters;
using DemoMVCEF.Filters;
using DemoMVCEF.ModelBinders;
namespace DemoMVCEF.Controllers
{

    //[Auth]
    public class HomeController : BaseController
    {
        CrimeMasterGoGoDBContext dbContext = new CrimeMasterGoGoDBContext();

        public IActionResult Index()
        {
            List<Emp> emps = dbContext.Emps.ToList();
            //ViewData["loggedInUser"] = HttpContext.Session.GetString("UserName");

            string userName = HttpContext.Session.GetString("UserName");
            if (userName == null)
            {
                userName = "Guest";
            }
            ViewBag.Title = "Welcome Home!";
            ViewBag.loggedInUser =  userName;
            return View(emps);
        }

        public IActionResult Create()
        {
            ViewBag.Title = "Create New Record";
            return View();
        }

        [HttpPost]
        public IActionResult Create([ModelBinder<SBModelBinder>] Emp emp)
        {
            if (ModelState.IsValid)
            {
                dbContext.Emps.Add(emp);
                dbContext.SaveChanges();
                return Redirect("/Home/Index");
            }
            else
            {
                return View(emp);
            }
        }

        public IActionResult Edit(int id)
        {
            if (id == 100)
            {
                throw new Exception("Some Exception!");
            }
            Emp emp = dbContext.Emps.Find(id);
            ViewBag.Title = "Edit Record Here";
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

        public IActionResult About()
        {
            ViewBag.Title = "About Us";
            return View();
        }

        public IActionResult Contact()
        {
            ViewBag.Title = "Contact Us";
            return View();
        }
    }

}
