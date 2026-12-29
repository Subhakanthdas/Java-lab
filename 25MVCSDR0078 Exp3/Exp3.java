class BankAccount {

    // Private fields
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String name, double initialBalance) {
        accountHolder = name;

        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            balance = 0;
        }
    }

    // Getter methods (Accessors)
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method (Mutator)
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Error: Balance cannot be negative!");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid withdrawal!");
        }
    }
}

// Driver class
public class Exp3 {
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("Harsha", 5000);

        System.out.println("Account Holder: "
            + account.getAccountHolder());

        System.out.println("Initial Balance: "
            + account.getBalance());

        // Test case 1: Deposit
        account.deposit(2000);

        // Test case 2: Withdraw
        account.withdraw(1000);

        // Test case 3: Try negative balance
        account.setBalance(-500);

        // Test case 4: Try excessive withdrawal
        account.withdraw(10000);

        // Final balance
        System.out.println("Final Balance: "
            + account.getBalance());
    }
}