//Task#02: Convert the procedural version into a Wallet class that holds balance as a private attribute and 
// has methods deposit(amount) and withdraw(amount). Use this keyword where appropriate.

package PROBLEM_04;

class Wallet{
    private double balance;
    
    Wallet(double balance)
    {
        this.balance=balance;
    }

    public void deposit(double amount)
    {
        this.balance+=amount;
    }
    public void withdraw(double amount)
    {
        this.balance-=amount;
    }
    //getter funtion to return a private attribute
    public double getBalance()
    {
        return balance;
    }

}

public class task2 {
    public static void main(String[] args) {
        Wallet w1=new Wallet(500);
        w1.deposit(100);
        w1.withdraw(50);
        System.out.println("remained balance : "+w1.getBalance());
    }
}
