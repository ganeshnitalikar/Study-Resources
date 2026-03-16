using Microsoft.AspNetCore.Mvc.Filters;
using System.Globalization;

namespace DemoMVCEF.Filters
{
    public class BaseAuthFilter : Attribute, IActionFilter
    {
        public virtual void OnActionExecuted(ActionExecutedContext context)
        {
        }

        public virtual void OnActionExecuting(ActionExecutingContext context)
        {
        }
    }
    public class Auth : BaseAuthFilter
    {
        public override void OnActionExecuting(ActionExecutingContext context)
        {
           string isloggedin= context.HttpContext.Session.GetString("isloggedin");

            if (isloggedin==null)
            {
                context.HttpContext.Response.Redirect("/Login/SignIn");
            }
        }
    }
}





