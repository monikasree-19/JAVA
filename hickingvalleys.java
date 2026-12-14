import java.util.Scanner;

public class hickingvalleys{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == 'U') {
                level++;
            } else {
                level--;
            }

            if (level == 0 && s.charAt(i) == 'U') {
                valleys++;
            }
        }

        System.out.println(valleys);

        sc.close();
    }
}