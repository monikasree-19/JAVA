class Main15 {
    public static void main(String[] args) {
        int a = 5, b = 10, c = 15;

        int result = a++ + ++b * c-- - --a;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(result);
    }
}