import java.util.Scanner;

public class sockmerchant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the sock colors:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int pairs = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] != -1) {

                for (int j = i + 1; j < n; j++) {

                    if (arr[i] == arr[j]) {

                        pairs++;

                        arr[j] = -1;

                        break;
                    }
                }

                arr[i] = -1;
            }
        }

        System.out.println("Total pairs: " + pairs);

        sc.close();
    }
}