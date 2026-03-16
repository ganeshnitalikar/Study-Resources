using DemoMVCEF.Models;
using Microsoft.AspNetCore.Cors;
using Microsoft.AspNetCore.Mvc;

// For more information on enabling Web API for empty projects, visit https://go.microsoft.com/fwlink/?LinkID=397860

namespace DemoMVCEF.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    [EnableCors(PolicyName = "policy3")]
    public class EmpsController : ControllerBase
    {
        CrimeMasterGoGoDBContext dbcontext = new CrimeMasterGoGoDBContext();
        [HttpGet]
        public IEnumerable<Emp> Get()
        {
            return dbcontext.Emps.ToList();
        }

        
        [HttpGet("{id}")]
        public Emp Get(int id)
        {
            return dbcontext.Emps.Find(id);
        }

        [HttpPost]
        public void Post([FromBody] Emp emp)
        {
            dbcontext.Emps.Add(emp);
            dbcontext.SaveChanges();
        }

        [HttpPut("{id}")]
        public void Put(int id, [FromBody] Emp emp)
        {
            Emp empToUpdate = dbcontext.Emps.Find(id);
            empToUpdate.Name = emp.Name;
            empToUpdate.Address = emp.Address;
            dbcontext.SaveChanges();
        }

        [HttpDelete("{id}")]
        public void Delete(int id)
        {
            Emp emp = dbcontext.Emps.Find(id);
            dbcontext.Emps.Remove(emp);
            dbcontext.SaveChanges();
        }
    }
}
