
import java.util.Arrays;

public class Main7 {

    // Method to compare byte arrays as unsigned values
    static int compareUnsignedHeaders(byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        int result1 = compareUnsignedHeaders(a, b);
        int result2 = compareUnsignedHeaders(a, c);

        System.out.println("Comparison of 200 and 50: " + result1);
        System.out.println("Comparison of 200 and 127: " + result2);

        // Assertions
        assert result1 > 0;
        assert result2 > 0;

        System.out.println("Both assertions passed!");
    }
}
