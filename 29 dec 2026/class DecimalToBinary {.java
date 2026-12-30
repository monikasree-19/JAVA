class DecimalToBinary {
    public static void main(String[] args) {

        int n = 25;
        int binary = 0;
        int position = 1;

        while (n > 0) {
            int remainder = n % 2;

            binary = binary + remainder * position;

            position = position * 10;

            n = n / 2;
        }

        System.out.println("Binary = " + binary);
    }
}