using DemoMVCEF.Logger;
using Microsoft.AspNetCore.Mvc.Filters;

namespace DemoMVCEF.Filters
{
    public class SBLogFilter : ActionFilterAttribute
    {
        public override void OnActionExecuting(ActionExecutingContext context)
        {
            FileLogger.CurrentLogger.Log(" Calling " + context.HttpContext.Request.Path.Value);
        }
        public override void OnActionExecuted(ActionExecutedContext context)
        {
            FileLogger.CurrentLogger.Log(" Called " + context.HttpContext.Request.Path.Value);
        }

        public override void OnResultExecuting(ResultExecutingContext context)
        {

            FileLogger.CurrentLogger.Log(" OnResultExecuting is getting called.");
        }

        public override void OnResultExecuted(ResultExecutedContext context)
        {
            FileLogger.CurrentLogger.Log(" OnResultExecuted is getting called.");
        }

    }


    //public class SBLogFilter : IActionFilter
    //{
    //    public void OnActionExecuted(ActionExecutedContext context)
    //    {
    //        throw new NotImplementedException();
    //    }

    //    public void OnActionExecuting(ActionExecutingContext context)
    //    {
    //        throw new NotImplementedException();
    //    }
    //}
}
