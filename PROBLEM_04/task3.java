//Task#03: Each wallet must have a unique, unchangeable id assigned at creation. Support two ways to construct a wallet:
//Wallet() → default initial balance 0
//Wallet() → given initial balance
//Use a counter to generate ids.


package PROBLEM_04;

class Wallet{
    private static int id_count=0;
    private final int id;
    private double balance;

    Wallet()
    {
        this.balance=0;
        id=++id_count;
    }
    Wallet(double balance){
        this.balance=balance;
        id=++id_count;
    }

    public void deposit(double amount)
    {
        this.balance+=amount;
    }
    public void withdraw(double amount)
    {
        this.balance-=amount;
    }
    
    public double getBalance()
    {
        return balance;
    }
    public int getId()
    {
        return id;
    }
    public static int getTotal()
    {
        return id_count;
    }
}
public class task3 {
    public static void main(String[] args) {
        Wallet w1=new Wallet();
        System.out.println("Wallet no "+w1.getId()+" Balance : "+w1.getBalance());
        Wallet w2=new Wallet(500);
        w2.deposit(150);
        w2.withdraw(45);
        System.out.println("Wallet no "+w2.getId()+" Balance : "+w2.getBalance());
        Wallet w3=new Wallet(700);
        w3.deposit(150);
        w3.withdraw(450);
        System.out.println("Wallet no "+w3.getId()+" Balance : "+w3.getBalance());
        System.out.println("total id count : "+Wallet.getTotal());
    }
}
