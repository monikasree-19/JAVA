class BinaryAddition {
    public static void main(String[] args) {

        int a = 1010;
        int b = 1101;

        int sum = 0;
        int carry = 0;
        int position = 1;

        while (a > 0 || b > 0 || carry > 0) {

            int r1 = a % 10;
            int r2 = b % 10;

            int total = r1 + r2 + carry;

            int digit = total % 2;
            carry = total / 2;

            sum = sum + digit * position;

            position = position * 10;

            a = a / 10;
            b = b / 10;
        }

        System.out.println("Binary Sum = " + sum);
    }
}