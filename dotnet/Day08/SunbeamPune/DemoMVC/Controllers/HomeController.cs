using Microsoft.AspNetCore.Mvc;
using DemoMVC.Models;

//namespace DemoMVC.Controllers.English
namespace DemoMVC.Controllers
{
    public class HomeController : Controller
    {
        //public HomeController()
        //{
            
        //}
        //public override void OnActionExecuting(ActionExecutingContext context)
        //{
        //}

        //public override void OnActionExecuted(ActionExecutedContext context)
        //{
        //}
        public IActionResult Index()
        {
            return View("ABC");
            //return View("ABC1");
        }

        public IActionResult Emps()
        {
            var emps = new List<Emp>()
            {
                new Emp(){ No = 11, Name = "ABC1", Address = "Pune1" },
                new Emp(){ No = 12, Name = "ABC2", Address = "Pune2" },
                new Emp(){ No = 13, Name = "ABC3", Address = "Pune3" }
            };

            return new JsonResult(emps);
        }


    }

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






