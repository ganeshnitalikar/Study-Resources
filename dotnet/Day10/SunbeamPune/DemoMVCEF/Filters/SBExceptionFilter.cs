using DemoMVCEF.Logger;
using Microsoft.AspNetCore.Diagnostics;

namespace DemoMVCEF.Filters
{
    public class SBExceptionFilter : IExceptionHandler
    {
        public ValueTask<bool> TryHandleAsync(HttpContext httpContext, Exception exception, CancellationToken cancellationToken)
        {
            FileLogger.CurrentLogger.Log("-------------------------------------");
            FileLogger.CurrentLogger.Log("Excpetion while calling " + httpContext.Request.Path.Value);


            FileLogger.CurrentLogger.Log("Actual Message : " + exception.Message);

            FileLogger.CurrentLogger.Log("Stack Trace : " + exception.StackTrace);
            FileLogger.CurrentLogger.Log("-------------------------------------");

            httpContext.Response.Redirect("/Show/Error");

           return  ValueTask.FromResult(true);
        }
    }
}








