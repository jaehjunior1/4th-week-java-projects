public class BankAccountStatus {
    public enum AccountStatus {
        ACTIVE {
            boolean canWithdraw() {
                return true;
            }
        },

        FROZEN {
            boolean canWithdraw() {
                return false;
            }
        },

        CLOSED {
            boolean canWithdraw() {
                return false;
            }
        };
        abstract boolean canWithdraw();
    }

    

    public static class BankAccount {
        double balance = 5000;
        AccountStatus status = AccountStatus.ACTIVE;

        public void withdraw(double amount) {
            if ( status.canWithdraw()) {
                balance -= amount;
                System.out.println("Withdrawal successful.  Balance: " + balance);
            } else {
                System.out.println("Withdrawal danied. Account is " + status);
            }
        }
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.withdraw(600);

        account.status = AccountStatus.FROZEN;
        account.withdraw(500);
    }
}
