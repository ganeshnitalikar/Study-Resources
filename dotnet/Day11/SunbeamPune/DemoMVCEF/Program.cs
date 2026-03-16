using DemoMVCEF.Filters;

namespace DemoMVCEF
{
    public class Program
    {
        public static void Main(string[] args)
        {
            var builder = WebApplication.CreateBuilder(args);

            //builder.Services.AddExceptionHandler<SBExceptionFilter>();
            builder.Services.AddSession();
            builder.Services.AddControllersWithViews();
            builder.Services.AddCors((corsoptions =>
            {
                corsoptions.AddPolicy("policy1", (policyBuilder) => 
                { 
                    policyBuilder.WithOrigins("sunbeaminfo.com")
                                 .WithMethods("GET")
                                 .WithHeaders("*");
                });

                corsoptions.AddPolicy("policy2", (policyBuilder) =>
                {
                    policyBuilder.WithOrigins("amazon.com")
                                 .WithMethods("GET, POST")
                                 .WithHeaders("*");
                });

                corsoptions.AddPolicy("policy3", (policyBuilder) =>
                {
                    policyBuilder.WithOrigins("*")
                                 .WithMethods("*")
                                 .WithHeaders("*");
                });
            }));

            var app = builder.Build();

            // Configure the HTTP request pipeline.
            if (!app.Environment.IsDevelopment())
            {
                app.UseExceptionHandler("/Home/Error");
            }
            
            app.UseStaticFiles();

            //app.UseExceptionHandler("/Show/Error");
            app.UseRouting();
            app.UseSession();
            app.UseCors();
            app.UseAuthorization();

            app.MapControllerRoute(
                name: "default",
                pattern: "{controller=Home}/{action=About}/{id?}");

            app.Run();
        }
    }
}
