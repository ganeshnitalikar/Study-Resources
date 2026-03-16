using DemoMVCEF.Filters;
using Microsoft.AspNetCore.Mvc;

namespace DemoMVCEF.Controllers
{
    [SBLogFilter]
    public class BaseController : Controller
    {

    }
}
