namespace _03_ButtonClick
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
            this.button1.Click += Button1_Click;
            this.MouseMove += Form1_MouseMove;
        }

        private void Form1_MouseMove(object? sender, MouseEventArgs e)
        {
            this.Text = $"({e.X}, {e.Y})";
        }

        private void Button1_Click(object? sender, EventArgs e)
        {
            MessageBox.Show("Button is Clicked!!");
        }
    }
}
