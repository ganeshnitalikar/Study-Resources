using DemoMVCEF.Models;
using Microsoft.AspNetCore.Mvc.ModelBinding;

namespace DemoMVCEF.ModelBinders
{
    public class SBModelBinder : IModelBinder
    {
        public Task BindModelAsync(ModelBindingContext bindingContext)
        {
            Emp emp = new Emp();
            emp.Name = 
                bindingContext.ValueProvider.GetValue("Name").Values[0]; ;
            emp.Address = 
                bindingContext.ValueProvider.GetValue("Address").Values[0];
    
            bindingContext.Result = ModelBindingResult.Success(emp);

            return Task.CompletedTask;
        }
    }
}
