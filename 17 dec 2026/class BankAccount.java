class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    static void setInterestRate(double rate) {
        interestRate = rate;
    }

    static double calculateInterest(double balance) {
        return (balance * interestRate) / 100;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
        System.out.println();
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(101, 10000);
        BankAccount b2 = new BankAccount(102, 20000);
        BankAccount b3 = new BankAccount(103, 30000);

        System.out.println("Initial Interest Rate: " + interestRate + "%");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        BankAccount.setInterestRate(8.0);

        System.out.println("Updated Interest Rate: " + interestRate + "%");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
    }
}