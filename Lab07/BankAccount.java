public class BankAccount {
    private double balance;

    // "saving account" function: stores the starting balance
    public void savingAccount(double initialBalance) {
        balance = initialBalance;
    }

    // (a) Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // (b) Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // (c) Check balance
    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }
}