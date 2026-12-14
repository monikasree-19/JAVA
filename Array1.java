import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[10];

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " values:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("The array values are:");

        for (int i = 0; i < 10; i++) {
            System.out.println(a[i]);
        }

        sc.close();
    }
}
