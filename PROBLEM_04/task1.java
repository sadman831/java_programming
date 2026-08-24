package PROBLEM_04;

public class task1 {
    static double deposit(double balance,double amount)
    {
        return balance+amount;
    }
    static double withdraw(double balance,double amount)
    {
        return balance-amount;
    }
    public static void main(String[] args) {
        double balance_1=100;
        double balance_2=500;
        balance_1=deposit(balance_1,450);
        balance_2=withdraw(balance_2,300);
        System.out.println("balance1 is : "+balance_1);
        System.out.println("balance2 is : "+balance_2);
    }
}
