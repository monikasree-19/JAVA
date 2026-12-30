class Main12 {
    public static void main(String[] args) {
        char ch = 'G';

        String result = (ch >= 'A' && ch <= 'Z') ? "Uppercase" :
                        (ch >= 'a' && ch <= 'z') ? "Lowercase" :
                        (ch >= '0' && ch <= '9') ? "Digit" :
                        "Special Character";

        System.out.println(result);
    }
}