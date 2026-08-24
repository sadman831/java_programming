class Wallet {
    // 1. Declare balance as a private attribute
    private double balance;

    // Constructor to set the initial balance
    public Wallet(double balance) {
        // Use 'this' to distinguish instance variable from parameter
        this.balance = balance; 
    }

    // 2. deposit(amount) method
    public double deposit(double amount) {
        // Use 'this' to explicitly refer to the object's balance
        this.balance = this.balance + amount;
        return this.balance;
    }

    // 3. withdraw(amount) method
    public double withdraw(double amount) {
        // Use 'this' to explicitly refer to the object's balance
        this.balance = this.balance - amount;
        return this.balance;
    }

    //Getter method (optional but best practice since balance is private)
    public double getBalance() {
        return this.balance;
    }
}

public class Surprise {
    public static void main(String[] args) {
        // Initialize two Wallet objects
        Wallet wallet1 = new Wallet(100.0);
        Wallet wallet2 = new Wallet(200.0);

        // Perform operations
        double newBalance1 = wallet1.deposit(50.0);
        double newBalance2 = wallet2.withdraw(75.0);

        // Print results
        System.out.println("Wallet 1 new balance: $" + newBalance1);
        System.out.println("Wallet 2 new balance: $" + newBalance2);
    }
}