
import java.util.Arrays;
import java.util.List;

public class Main10 {

    static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {
            "Manager", "Developer", "Tester"
        };

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(roster));

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println("After Reset:");
        System.out.println(list);

        // Modify an existing element
        list.set(0, "Admin");

        System.out.println("After Modification:");
        System.out.println(Arrays.toString(roster));

        // Try adding a new element
        try {
            list.add("Designer");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements!");
        }
    }
}
```java
import java.util.Arrays;
import java.util.List;

public class Main10 {

    static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {
            "Manager", "Developer", "Tester"
        };

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(roster));

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println("After Reset:");
        System.out.println(list);

        // Modify an existing element
        list.set(0, "Admin");

        System.out.println("After Modification:");
        System.out.println(Arrays.toString(roster));

        // Try adding a new element
        try {
            list.add("Designer");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements!");
        }
    }
}
```