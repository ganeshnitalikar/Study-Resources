using System.ComponentModel.DataAnnotations;

namespace DemoMVCEF.ValidationAttributes
{
    public class SBValidation: ValidationAttribute
    {
        public override bool IsValid(object? value)
        {
            if (value!= null)
            {
                if (value.ToString() == "1234")
                {
                    return false;
                }
                else
                {
                    return true;
                }
            }
            return false;
        }
    }
}
