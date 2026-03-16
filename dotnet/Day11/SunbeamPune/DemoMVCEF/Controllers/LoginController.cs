using DemoMVCEF.Models;
using Microsoft.AspNetCore.Mvc;

namespace DemoMVCEF.Controllers
{
    public class LoginController : Controller
    {
        public IActionResult SignIn()
        {
            return View();
        }

        [HttpPost]
        public IActionResult SignIn(SBUser user)
        {
            if (ModelState.IsValid)
            {
                if (user.UserName == "mahesh" && user.Password == "mahesh@123")
                {
                    HttpContext.Session.SetString("isloggedin", "true");
                    HttpContext.Session.SetString("UserName", user.UserName);
                    return Redirect("/Home/Index");
                }
                else
                {
                    ViewBag.Message = "Invalid Credentials!";
                    return View();
                }
            }
            else
            {
                return View(user);
            }
        }

        public IActionResult Signout()
        {
            HttpContext.Session.Remove("isloggedin");
            HttpContext.Session.Remove("UserName");
            return Redirect("/Login/SignIn");
        }
    }
}
