class Main8 {
    public static void main(String[] args) {
        int mark = 85;

        String grade = mark >= 90 ? "A" :
                       mark >= 80 ? "B" :
                       mark >= 70 ? "C" :
                       mark >= 60 ? "D" : "Fail";

        System.out.println(grade);
    }
}