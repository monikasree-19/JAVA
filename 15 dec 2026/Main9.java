class Notification {
    String recipient;
    String message;

    // Parameterized constructor
    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Copy constructor
    Notification(Notification other) {
        this.recipient = other.recipient;
        this.message = other.message;
    }

    void send() {
        System.out.println("Sending notification...");
    }
}

// Email Notification
class EmailNotification extends Notification {
    String subject;
    boolean hasAttachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean hasAttachment) {
        super(recipient, message);
        this.subject = subject;
        this.hasAttachment = hasAttachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification other) {
        super(other);
        this.subject = other.subject;
        this.hasAttachment = other.hasAttachment;
    }

    @Override
    void send() {
        System.out.println("\n--- EMAIL NOTIFICATION ---");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + hasAttachment);
    }
}

// SMS Notification
class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification other) {
        super(other);
        this.phoneNumber = other.phoneNumber;
        this.characterLimit = other.characterLimit;
    }

    @Override
    void send() {
        System.out.println("\n--- SMS NOTIFICATION ---");
        System.out.println("Recipient: " + recipient);
        System.out.println("Phone Number: " + phoneNumber);

        String smsMessage = message;

        if (smsMessage.length() > characterLimit) {
            smsMessage = smsMessage.substring(0, characterLimit);
        }

        System.out.println("Message: " + smsMessage);
        System.out.println("Character Limit: " + characterLimit);
    }
}

// Push Notification
class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification other) {
        super(other);
        this.deviceId = other.deviceId;
        this.priority = other.priority;
    }

    @Override
    void send() {
        System.out.println("\n--- PUSH NOTIFICATION ---");
        System.out.println("Recipient: " + recipient);
        System.out.println("Device ID: " + deviceId);
        System.out.println("Message: " + message);
        System.out.println("Priority: " + priority);
    }
}

// Main class
public class Main9 {
    public static void main(String[] args) {

        String recipient = "Monika";
        String message = "Your college event registration is successful.";

        // Creating notifications
        EmailNotification email =
                new EmailNotification(recipient, message,
                        "Event Registration", true);

        SMSNotification sms =
                new SMSNotification(recipient, message,
                        "9876543210", 30);

        PushNotification push =
                new PushNotification(recipient, message,
                        "DEVICE123", "High");

        // Sending through all three channels
        email.send();
        sms.send();
        push.send();

        // Creating copies using copy constructors
        System.out.println("\n--- RESENDING COPIED NOTIFICATIONS ---");

        EmailNotification emailCopy =
                new EmailNotification(email);

        SMSNotification smsCopy =
                new SMSNotification(sms);

        PushNotification pushCopy =
                new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}