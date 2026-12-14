
import java.util.Arrays;

public class Main4 {

    static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        // Copy the factors array
        double[] balances = Arrays.copyOf(factors, factors.length);

        // Calculate cumulative product
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Multiply each result by initial capital
        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] * initialCapital;
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000.0;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(
                initialCapital, factors);

        System.out.println("Daily Balances:");
        System.out.println(Arrays.toString(result));

        // Validate whether all balances are finite
        boolean valid = Arrays.stream(result)
                .allMatch(Double::isFinite);

        System.out.println("All balances are finite: " + valid);
    }
}