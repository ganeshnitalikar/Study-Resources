// Same as previous Demo - 01_Events
// BalanceHandler delegate signature is standardized.
//      (Account acc, BalanceEventArgs e)
// BalanceEventArgs inherited from EventArgs to keep TxTime and Amount.

namespace _02_ImprovedEvents
{
    class BalanceEventArgs : EventArgs
    {
        public double TxAmount { get; set; }
        public DateTime TxTime { get; set; }
        // ...
    }
    delegate void BalanceHandler(Account acc, BalanceEventArgs e);
    class Account
    {
        public int Id { get; set; }
        public string Type { get; set; }
        public double Balance { get; set; }
        private event BalanceHandler _lowBalance = null;
        public event BalanceHandler LowBalance {
            add { this._lowBalance += value; }
            remove { this._lowBalance -= value; }
        }
        public void Deposit(double amount)
        {
            this.Balance += amount;
        }
        public void Withdraw(double amount)
        {
            if (amount > Balance)
            {
                if (_lowBalance != null)
                {
                    BalanceEventArgs e = new BalanceEventArgs()
                    {
                        TxAmount = amount,
                        TxTime = DateTime.Now,
                    };
                    _lowBalance(this, e);
                }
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
        public static void SendLowBalanceSMS(Account acc, BalanceEventArgs e)
        {
            string msg = $"SMS: Account {acc.Id} has Low Balance while withdrawing amount Rs. {e.TxAmount} on {e.TxTime}.";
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


    internal class Program
    {
        static void Main(string[] args)
        {
            HdfcBank hdfc = new HdfcBank();
            hdfc.TestTransactions();
        }
    }
}
