/**
 * CSA0904 - Programming in Java | Session 7 - Lab Experiment 13
 * BankAccount Class supporting deposit, withdraw with validation, and balance queries.
 */

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = Math.max(0.0, initialBalance);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.printf("[ERROR] Deposit failed: Amount Rs.%.2f must be positive.%n", amount);
            return false;
        }
        balance += amount;
        System.out.printf("[OK] Deposited Rs.%.2f | New Balance: Rs.%.2f%n", amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.printf("[ERROR] Withdrawal failed: Amount Rs.%.2f must be positive.%n", amount);
            return false;
        }
        if (amount > balance) {
            System.out.printf("[ERROR] Withdrawal failed: Insufficient funds (Requested: Rs.%.2f, Available: Rs.%.2f)%n",
                    amount, balance);
            return false;
        }
        balance -= amount;
        System.out.printf("[OK] Withdrawn Rs.%.2f | Remaining Balance: Rs.%.2f%n", amount, balance);
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public void printSummary() {
        System.out.printf("Account Summary -> No: %s | Holder: %s | Balance: Rs.%.2f%n",
                accountNumber, accountHolder, balance);
    }
}

public class Exp13_BankAccount {
    public static void main(String[] args) {
        System.out.println("=== Exp 13: BankAccount Operations ===");
        BankAccount acc = new BankAccount("SB-2026-042", "N. Jashwanth Royal", 10000.00);
        acc.printSummary();

        acc.deposit(2500.50);
        acc.withdraw(4000.00);
        acc.deposit(-500.00);      // Invalid deposit
        acc.withdraw(0.00);        // Invalid withdrawal
        acc.withdraw(15000.00);    // Overdraft attempt
        acc.withdraw(1500.50);

        System.out.printf("Final Balance Query: Rs.%.2f%n", acc.getBalance());
        acc.printSummary();
    }
}
