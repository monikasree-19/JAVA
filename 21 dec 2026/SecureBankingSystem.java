abstract class Account {

    final int accountNumber;
    final double minimumBalance = 1000;

    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class SecureBankingSystem {

    public static void main(String[] args) {

        SavingsAccount savings =
                new SavingsAccount(101, 5000);

        CurrentAccount current =
                new CurrentAccount(102, 5000);

        System.out.println("Savings Account");

        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println();

        System.out.println("Current Account");

        current.deposit(1000);
        current.withdraw(5000);
        current.displayBalance();
    }
}