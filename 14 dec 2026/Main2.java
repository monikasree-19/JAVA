`
import java.util.Arrays;
import java.util.Comparator;

public class main2 {

    static void rankPlayers(String[] players, int[] scores) {

        Integer[] index = new Integer[players.length];

        // Store original indices
        for (int i = 0; i < index.length; i++) {
            index[i] = i;
        }

        // Sort indices based on scores and player names
        Arrays.sort(index, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {

                // Higher score comes first
                if (scores[a] != scores[b]) {
                    return Integer.compare(scores[b], scores[a]);
                }

                // Alphabetical order when scores are equal
                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        // Create sorted player array
        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < index.length; i++) {
            sortedPlayers[i] = players[index[i]];
        }

        // Copy sorted names back into original array
        System.arraycopy(
            sortedPlayers, 0,
            players, 0,
            players.length
        );
    }

    public static void main(String[] args) {

        String[] players = {
            "Monika", "arun", "Bala", "Divya"
        };

        int[] scores = {
            90, 95, 90, 85
        };

        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(players));

        rankPlayers(players, scores);

        System.out.println("After Sorting:");
        System.out.println(Arrays.toString(players));

        System.out.println("Original Scores:");
        System.out.println(Arrays.toString(scores));
    }
}