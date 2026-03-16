using Microsoft.AspNetCore.Mvc;
using DemoMVC.Models;

//https://responsivetesttool.com/
//namespace DemoMVC.Controllers.English
namespace DemoMVC.Controllers
{
    public class HomeController: Controller
    {
        EmpDBContext dbContext = new EmpDBContext();
        public IActionResult Index()
        {
            List<Emp> emps = dbContext.GetData();
            return View(emps);
        }

        public IActionResult Create()
        {
            return View();
        }

        public IActionResult AfterCreate(Emp emp)
        {
            dbContext.Add(emp);
            return Redirect("/Home/Index");
        }

        public IActionResult Edit(int id)
        {
            Emp emp = dbContext.Search(id);
            return View(emp);
        }
        public IActionResult AfterEdit(Emp emp)
        {
            dbContext.Update(emp);
            return Redirect("/Home/Index");
        }

        public IActionResult Delete(int id)
        {
            dbContext.Remove(id);
            return Redirect("/Home/Index");
        }

    }



    //public class HomeController : Controller
    //{
    //    //public HomeController()
    //    //{

    //    //}
    //    //public override void OnActionExecuting(ActionExecutingContext context)
    //    //{
    //    //}

    //    //public override void OnActionExecuted(ActionExecutedContext context)
    //    //{
    //    //}
    //    public IActionResult Index()
    //    {
    //        Emp emp = new Emp() { No = 1, Name = "Sanjeev", Address = "Pune" };
    //        return View("ABC",emp);
    //        //return View("ABC1");
    //    }

    //    public IActionResult Emps()
    //    {
    //        var emps = new List<Emp>()
    //        {
    //            new Emp(){ No = 11, Name = "ABC1", Address = "Pune1" },
    //            new Emp(){ No = 12, Name = "ABC2", Address = "Pune2" },
    //            new Emp(){ No = 13, Name = "ABC3", Address = "Pune3" }
    //        };

    //        return new JsonResult(emps);
    //    }


    //}

    //public class MyViewEngine : IViewEngine
    //{
    //    public ViewEngineResult FindView(ActionContext context, string viewName, bool isMainPage)
    //    {
    //        //search for .CSHTML like extentions
    //        throw new NotImplementedException();
    //    }

    //    public ViewEngineResult GetView(string? executingFilePath, string viewPath, bool isMainPage)
    //    {
    //        throw new NotImplementedException();
    //    }
    //}

}




//namespace DemoMVC.Controllers.French
//{
//    public class HomeController: Controller
//    {
//        public IActionResult Index()
//        {
//            return null;
//        }
//    }
//}


//namespace CF
//{
//    public class MyControllerFactory : IControllerFactory
//    {
//        public object CreateController(ControllerContext context)
//        {
//            //context.HttpContext.Request.Headers["Languages"]
//            throw new NotImplementedException();
//        }

//        public void ReleaseController(ControllerContext context, object controller)
//        {
//            throw new NotImplementedException();
//        }
//    }
//}






