package Inheritance;

class Account
{
    public String AccNo;
    public String Name;
    public String Address;
    public long Phno;
    public String DOB;
    public long Balance;
    public Account(String acc,String name,String add,long Phno,String DOB,long Balance)
    {
        this.AccNo=acc;
        this.Name=name;
        this.Address=add;
        this.Phno=Phno;
        this.DOB=DOB;
        this.Balance=Balance;
    }
    public Account() {
        this.AccNo = "";
        this.Name = "";
        this.Address = "";
        this.Phno = 0;
        this.DOB = "";
        this.Balance = 0;
    }

    public String getAccNo(){return AccNo;}
    public String getName(){return Name;}
    public String getAddress(){return Address;}
    public long getPhno(){return Phno;}
    public String getDOB(){return DOB;}
    public long getBalance(){return Balance;}
    public void SetAddress(String Address)
    {
        this.Address=Address;
    }
    public void SetPhno(int Phno)
    {
        this.Phno=Phno;
    }
}
class SavingsAccount extends Account
{
    public SavingsAccount(String acc, String name, String add, long phNo, String dob, long balance) {
        super(acc, name, add, phNo, dob, balance);
    }
    public void Deposit(int amount)
    {
        Balance+=amount;
    }
    public void Withdraw(int Amount)
    {
        Balance-=Amount;
    }
}
class LoanAccount extends Account
{
    public LoanAccount(String acc, String name, String add, long phNo, String dob, long balance) {
        super(acc, name, add, phNo, dob, balance);
    }
    public void payEMI(long amt)
    {
        Balance-=amt;
    }
    public void repay(long amt)
    {
        if(Balance==amt)
            Balance=0;
    }
}
public class Example2 {
    public static void main(String[] args)
    {
        //account
        Account obj=new Account("22641A6763","lokesh","1-71-nandanamarella",934651543,"08/05/2005",1000000);
        System.out.println("Account Holder: " + obj.getName());
        System.out.println("Account Balance: " + obj.getBalance());
        //savings account
        SavingsAccount obj1 = new SavingsAccount("12345SAV", "loki", "123 Elm Street", 1234567890, "01/01/1980", 5000);
        System.out.println("\nSavings Account Holder: " + obj1.getName());
        obj1.Deposit(2000);
        obj1.Withdraw(1000);
        System.out.println(obj1.getBalance());
        //loan account
        LoanAccount obj2 = new LoanAccount("98765LN", "harshith", "456 Oak Avenue", 987654321, "02/02/1990", 30000);
        System.out.println("\nLoan Account Holder: " + obj2.getName());
        obj2.payEMI(5000);
        System.out.println(obj2.getBalance());
        obj2.repay(25000);
        System.out.println(obj2.getBalance());
    }
}
