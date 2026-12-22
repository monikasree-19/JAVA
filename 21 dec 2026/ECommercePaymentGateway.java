abstract class Payment {

    final int transactionId;
    double paymentAmount;

    Payment(int transactionId, double paymentAmount) {
        this.transactionId = transactionId;
        this.paymentAmount = paymentAmount;
    }

    void validateTransaction() {

        if (paymentAmount > 0) {
            System.out.println("Transaction is valid");
        } else {
            System.out.println("Invalid payment amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {

        if (paymentAmount > 0) {
            System.out.println("Processing Credit Card Payment");
            System.out.println("Payment successful");
        } else {
            System.out.println("Payment failed");
        }
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {

        if (paymentAmount > 0) {
            System.out.println("Processing UPI Payment");
            System.out.println("Payment successful");
        } else {
            System.out.println("Payment failed");
        }
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {

        if (paymentAmount > 0) {
            System.out.println("Processing Net Banking Payment");
            System.out.println("Payment successful");
        } else {
            System.out.println("Payment failed");
        }
    }
}

public class ECommercePaymentGateway {

    public static void main(String[] args) {

        CreditCard card = new CreditCard(101, 5000);

        UPI upi = new UPI(102, 2000);

        NetBanking netBanking = new NetBanking(103, 3000);

        System.out.println("Credit Card Payment");
        card.validateTransaction();
        card.processPayment();

        System.out.println();

        System.out.println("UPI Payment");
        upi.validateTransaction();
        upi.processPayment();

        System.out.println();

        System.out.println("Net Banking Payment");
        netBanking.validateTransaction();
        netBanking.processPayment();
    }
}