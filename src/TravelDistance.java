
import java.util.*;
import java.util.stream.*;

public class TravelDistance {
    public static void main(String[] args) {
        List<Integer> distances = Arrays.asList(120, 150, 80, 100);

        int total = distances.stream()
                             .reduce(0, (a, b) -> a + b);

        System.out.println("Total Distance Covered: " + total + " km");
    }
}
