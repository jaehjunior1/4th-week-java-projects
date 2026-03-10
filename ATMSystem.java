import java.util.Scanner;

public class ATMSystem {

     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BankAccount[] accounts = new BankAccount[4];

        accounts[0] = new BankAccount("Huzaifa Muhammad", 90000);
        accounts[1] = new BankAccount("Abdullahi Abdullahi", 80000);
        accounts[2] = new BankAccount("Umar Yunus Andu", 6000);
        accounts[3] = new BankAccount("Hassan Jaeh", 100);

        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        BankAccount currentAccount = null;

        
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].getOwnerName().equalsIgnoreCase(name)) {
                currentAccount = accounts[i];
                break;
            }
        }
        if (currentAccount == null) {
            System.out.println("Account not found!");
            scanner.close();
            return;
        }

        int choice;

        do{
            System.out.println("\n---ATM MENU---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("Choose an option: ");

            choice = scanner.nextInt();

                if (choice == 1) {
                    System.out.println("Balance: " + currentAccount.getBalance());
                } else if (choice == 2) {
                    System.out.println("Enter deposit amount: ");
                    double amount = scanner.nextDouble();
                    currentAccount.deposit(amount);
                }else if (choice == 3) {
                    System.out.println("Enter withdrawal amount: ");
                    double amount = scanner.nextDouble();
                    currentAccount.withdraw(amount);
                }else if (choice == 4) {
                    System.out.println("Thank you for using the ATM");
                }else {
                    System.out.println("Invalid choice" );
                }

                
                    
                }while (choice != 4);

                        scanner.close();
    }
}
