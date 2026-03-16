// interface IBackendDeveloper
//      void Develop();
// interface IFrontendDeveloper
//      void Develop();
// class FresherFullStackDeveloper
//      void Develop() -- Develops both
// class ExperiencedFullStackDeveloper
//      void Develop() -- Expert in Backend & Frontend ??

namespace _04_OopInterfaces
{
    interface IBackendDev
    {
        void DbCoding();
        void Develop();
    }
    interface IFrontendDev
    {
        void UICoding();
        void Develop();
    }
    class FresherFullStackDev : IBackendDev, IFrontendDev
    {
        public void DbCoding()
        {
            Console.WriteLine("Fresher FullStackDev: Db Coding"); ;
        }
        public void UICoding()
        {
            Console.WriteLine("Fresher FullStackDev: UI Coding"); ;
        }
        // Implicit interface implementation
        // if multiple base interfaces have same method signature, the common
        //      implementation given in derived class.
        public void Develop()
        {
            Console.WriteLine("Fresher developing Backend & Frontend");
        }
    }
    class ExperiencedFullStackDeveloper : IBackendDev, IFrontendDev
    {
        public void DbCoding()
        {
            Console.WriteLine("Experienced FullStackDev: Db Coding"); ;
        }
        public void UICoding()
        {
            Console.WriteLine("Experienced FullStackDev: UI Coding"); ;
        }
        // Need separate implementation for IBackendDev.Develop() and IFrontendDev.Develop()
        // explicit interface implmentation
        void IBackendDev.Develop()
        {
            Console.WriteLine("Experienced FullStackDev: Backend Dev Expert"); ;
        }
        void IFrontendDev.Develop()
        {
            Console.WriteLine("Experienced FullStackDev: Frontend Dev Expert"); ;
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            #region FresherFullStackDev - Implicit Interface Impl - Calls 
            FresherFullStackDev fresher = new FresherFullStackDev();
            fresher.DbCoding();
            fresher.UICoding();
            fresher.Develop();
            IBackendDev fresher1 = fresher;
            fresher1.DbCoding();
            fresher1.Develop();
            IFrontendDev fresher2 = fresher;
            fresher2.UICoding();
            fresher2.Develop();
            #endregion

            #region ExperiencedFullStackDeveloper - Explicit Interface Impl - Calls 
            ExperiencedFullStackDeveloper expert = new ExperiencedFullStackDeveloper();
            //expert.Develop(); // Error: method is not public
            IBackendDev expert1 = expert;
            expert1.Develop(); // calls IBackendDev.Develop() from ExperiencedFullStackDeveloper
            IFrontendDev expert2 = expert;
            expert2.Develop(); // calls IFrontendDev.Develop() from ExperiencedFullStackDeveloper
            #endregion
        }
    }
}
