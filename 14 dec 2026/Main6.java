
import java.util.Arrays;

public class Main6 {

    // Method to compare two nested arrays
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    // Method to generate hash value
    static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Java", 100, 95.5},
            {"Python", 200, 85.5}
        };

        Object[][] sheet2 = {
            {"Java", 100, 95.5},
            {"Python", 200, 85.5}
        };

        boolean result = areSheetsEqual(sheet1, sheet2);

        System.out.println("Are sheets equal? " + result);

        int hash1 = sheetDigest(sheet1);
        int hash2 = sheetDigest(sheet2);

        System.out.println("Sheet 1 Digest: " + hash1);
        System.out.println("Sheet 2 Digest: " + hash2);

        System.out.println("Are digests equal? " + (hash1 == hash2));
    }
}
