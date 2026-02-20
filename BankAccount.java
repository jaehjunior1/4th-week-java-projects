public class BankAccount {

    String ownerName;
    double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }
    public double getBalance() {
        return balance;
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }else {
            System.out.println("Insufficient balance");
        }
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        }else {
            System.out.println("Invalid amount!");
        }
    }
    // public void Withdraw(double amount) {
    //     if (amount <= balance) {
    //         balance -= amount;
    //         System.out.println("Withdrawal successful");
    //     }else {
    //         System.out.println("Insufficient balance");
    //     }
    // }
}