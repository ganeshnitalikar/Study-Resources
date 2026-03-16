using Microsoft.AspNetCore.Mvc;

namespace DemoMVCEF.Controllers
{
    public class ShowController : Controller
    {
        public IActionResult Error()
        {
            return View();
        }
    }
}
