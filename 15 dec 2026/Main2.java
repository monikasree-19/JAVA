class BankAccount {

    protected int accountNumber;
    protected String holderName;
    protected double balance;

    // Default constructor
    BankAccount() {
        System.out.println("BankAccount default constructor");
    }

    // Parameterized constructor
    BankAccount(int accountNumber, String holderName, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Default constructor
    SavingsAccount() {
        System.out.println("SavingsAccount default constructor");
    }

    // Copy constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {

        super(account.accountNumber, account.holderName, account.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdraw method
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {

            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining Balance: " + balance);

        } else {

            System.out.println("Withdrawal rejected");
            System.out.println("Minimum balance must be maintained");
        }
    }

    // Credit interest method
    void creditInterest() {

        double interest = balance * interestRate / 100;

        balance = balance + interest;

        System.out.println("Interest Credited: " + interest);
        System.out.println("Updated Balance: " + balance);
    }

    void display() {

        super.display();

        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class Main2 {

    public static void main(String[] args) {

        // Existing bank account
        BankAccount b1 = new BankAccount(101, "Arun", 10000);

        // Create savings account by copying existing account
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("\n--- Savings Account Details ---");
        s1.display();

        // Successful withdrawal
        System.out.println("\n--- Successful Withdrawal ---");
        s1.withdraw(3000);

        // Rejected withdrawal
        System.out.println("\n--- Rejected Withdrawal ---");
        s1.withdraw(6000);

        // Credit interest
        System.out.println("\n--- Interest Calculation ---");
        s1.creditInterest();
    }
}