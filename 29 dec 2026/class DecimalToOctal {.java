class DecimalToOctal {
    public static void main(String[] args) {

        int n = 25;
        int octal = 0;
        int position = 1;

        while (n > 0) {
            int remainder = n % 8;

            octal = octal + remainder * position;

            position = position * 10;

            n = n / 8;
        }

        System.out.println("Octal = " + octal);
    }
}