class DecimalToHexadecimal {
    public static void main(String[] args) {

        int n = 254;
        String hex = "";

        while (n > 0) {
            int remainder = n % 16;

            if (remainder < 10) {
                hex = remainder + hex;
            } else {
                hex = (char)(remainder - 10 + 'A') + hex;
            }

            n = n / 16;
        }

        System.out.println("Hexadecimal = " + hex);
    }
}