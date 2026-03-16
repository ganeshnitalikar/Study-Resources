using System.ComponentModel.DataAnnotations;

namespace DemoMVCEF.Models
{
    public class SBUser
    {
        [Required(ErrorMessage = "User name can not be empty!")]
        public string UserName { get; set; }

        [Required(ErrorMessage = "Password can not be empty!")]
        public string Password { get; set; }
    }
}
