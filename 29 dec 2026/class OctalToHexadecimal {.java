class OctalToHexadecimal {
    public static void main(String[] args) {
        int octal = 25;
        int decimal = 0;
        int power = 1;

        // Octal to Decimal
        while (octal > 0) {
            int remainder = octal % 10;
            decimal = decimal + remainder * power;
            power = power * 8;
            octal = octal / 10;
        }

        // Decimal to Hexadecimal
        String hex = "";

        while (decimal > 0) {
            int remainder = decimal % 16;

            if (remainder < 10) {
                hex = remainder + hex;
            } else {
                hex = (char)(remainder - 10 + 'A') + hex;
            }

            decimal = decimal / 16;
        }

        System.out.println("Hexadecimal = " + hex);
    }
}