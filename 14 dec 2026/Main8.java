
import java.util.Arrays;

public class Main8 {

    // Event class
    static class Event {
        String name;

        Event(String name) {
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    // Method to increase array capacity
    static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller than current capacity"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Tech Fest"),
            new Event("Hackathon")
        };

        System.out.println("Original Queue:");
        System.out.println(Arrays.toString(current));

        Event[] newQueue = growQueue(current, 4);

        System.out.println("Expanded Queue:");
        System.out.println(Arrays.toString(newQueue));
    }
