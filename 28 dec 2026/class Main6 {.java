class Main6 {
    public static void main(String[] args) {
        int a = 15, b = 30, c = 20;

        int largest = (a > b) ?
                      (a > c ? a : c) :
                      (b > c ? b : c);

        System.out.println(largest);
    }
}