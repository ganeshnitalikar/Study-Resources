// BalanceHanlder delegate (account, amount)
// class Account
//     - Deposit() and Withdraw()
//     - LowBalance event
// Banks handling LowBalance with different strategies
//      and TestTransaction() method.
//  Bank1
//     - Send SMS
//  Bank2
//     - Send SMS & Email
//  Bank3
//     - Phone Call

namespace _01_Events
{
    delegate void BalanceHandler(Account acc, double amt);
    class Account
    {
        public int Id { get; set; }
        public string Type { get; set; }
        public double Balance { get; set; }
        public event BalanceHandler LowBalance = null;
        public void Deposit(double amount)
        {
            this.Balance += amount;
        }
        public void Withdraw(double amount)
        {
            if(amount > Balance)
            {
                if (LowBalance != null)
                    LowBalance(this, amount);
            }
            else
                this.Balance -= amount;
        }
        public override string ToString()
        {
            return $"Account: Id={this.Id}, Type={this.Type}, Balance={this.Balance}";
        }
    }

    class HdfcBank
    {
        public static void SendLowBalanceSMS(Account acc, double amount)
        {
            string msg = $"SMS: Account {acc.Id} has Low Balance while withdrawing amount Rs. {amount}.";
            Console.WriteLine(msg);
        }
        public void TestTransactions()
        {
            Account acc = new Account() { Id = 1, Type = "Saving", Balance = 2000.0 };
            acc.LowBalance += SendLowBalanceSMS;
            Console.WriteLine("Initial State: " + acc);
            acc.Deposit(500);
            Console.WriteLine("After Deposit(500): " + acc);
            acc.Withdraw(1000);
            Console.WriteLine("After Withdraw(1000): " + acc);
            acc.Withdraw(2000);
            Console.WriteLine("After Withdraw(2000): " + acc);
        }
    }

    class SbiBank
    {
        public static void SendLowBalanceSMS(Account acc, double amount)
        {
            string msg = $"SMS: Account {acc.Id} has Low Balance while withdrawing amount Rs. {amount}.";
            Console.WriteLine(msg);
        }
        public static void SendLowBalanceEmail(Account acc, double amount)
        {
            string msg = $"Email: Account {acc.Id} has Low Balance while withdrawing amount Rs. {amount}.";
            Console.WriteLine(msg);
        }
        public void TestTransactions()
        {
            Account acc = new Account() { Id = 1, Type = "Saving", Balance = 2000.0 };
            acc.LowBalance += SendLowBalanceSMS;
            acc.LowBalance += SendLowBalanceEmail;
            Console.WriteLine("Initial State: " + acc);
            acc.Deposit(500);
            Console.WriteLine("After Deposit(500): " + acc);
            acc.Withdraw(1000);
            Console.WriteLine("After Withdraw(1000): " + acc);
            acc.Withdraw(2000);
            Console.WriteLine("After Withdraw(2000): " + acc);
        }
    }

    class CitiBank
    {
        public static void MakeLowBalancePhoneCall(Account acc, double amount)
        {
            string msg = $"PhoneCall: Account {acc.Id} has Low Balance while withdrawing amount Rs. {amount}.";
            Console.WriteLine(msg);
        }
        public void TestTransactions()
        {
            Account acc = new Account() { Id = 1, Type = "Saving", Balance = 2000.0 };
            acc.LowBalance += MakeLowBalancePhoneCall;
            Console.WriteLine("Initial State: " + acc);
            acc.Deposit(500);
            Console.WriteLine("After Deposit(500): " + acc);
            acc.Withdraw(1000);
            Console.WriteLine("After Withdraw(1000): " + acc);
            acc.Withdraw(2000);
            Console.WriteLine("After Withdraw(2000): " + acc);
        }
    }

    internal class Program
    {
        static void Main(string[] args)
        {
            //HdfcBank hdfc = new HdfcBank();
            //hdfc.TestTransactions();
            //SbiBank sbi = new SbiBank();
            //sbi.TestTransactions();
            CitiBank citi = new CitiBank();
            citi.TestTransactions();
        }
    }
}
