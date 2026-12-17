class LoginSecurity {

    String username;
    int attempts = 0;

    static int MAX_ATTEMPTS;

    // Static block
    static {
        MAX_ATTEMPTS = 3;

        System.out.println("Security Policy Loaded");
        System.out.println("Maximum Login Attempts: " + MAX_ATTEMPTS);
        System.out.println();
    }

    // Constructor
    LoginSecurity(String name) {
        username = name;
    }

    // Static method
    static boolean canAttempt(LoginSecurity user) {

        return user.attempts < MAX_ATTEMPTS;
    }

    // Login method
    void login(String password) {

        if (!canAttempt(this)) {
            System.out.println(username + " account is locked.");
            return;
        }

        if (password.equals("java123")) {

            System.out.println(username + " Login Successful!");

        } else {

            attempts++;

            System.out.println(username + " Incorrect Password!");
            System.out.println("Attempts: " + attempts);

            if (attempts == MAX_ATTEMPTS) {
                System.out.println(username + " Account Locked!");
            }
        }

        System.out.println();
    }

    // Display status
    void displayStatus() {

        System.out.println("Username: " + username);
        System.out.println("Attempts: " + attempts);

        if (canAttempt(this)) {
            System.out.println("Status: Account Active");
        } else {
            System.out.println("Status: Account Locked");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        LoginSecurity u1 = new LoginSecurity("Arun");
        LoginSecurity u2 = new LoginSecurity("Priya");
        LoginSecurity u3 = new LoginSecurity("Kavin");

        // User 1: Successful login
        u1.login("java123");

        // User 2: Incorrect password
        u2.login("wrong1");
        u2.login("wrong2");

        // User 3: Account locking
        u3.login("wrong1");
        u3.login("wrong2");
        u3.login("wrong3");

        // Another attempt after account locking
        u3.login("java123");

        // Display user status
        u1.displayStatus();
        u2.displayStatus();
        u3.displayStatus();
    }
}