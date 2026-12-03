
import java.util.Scanner;

public class Array2ndlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a= new int[10];

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " values:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int largest = a[0];
        int second = a[0];
 
        for (int i = 0; i < n; i++) {
            if (a[i] > largest) {
                second = largest;
                largest = a[i];
            }
            else if (a[i] > second && a[i] != largest) {
                second = a[i];
            }
        }

        System.out.println("Second largest = " + second);

        sc.close();
    }
}

