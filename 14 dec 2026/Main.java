import java.util.Arrays;

public class Main {

    static double[] extractWindow(double[] samples, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid range");
        }

        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {

        double[] samples = {
            10.