
import java.util.*;
import java.util.stream.*;

public class SalaryProcessor {
    public static void main(String[] args) {
        List<Double> salaries = Arrays.asList(25000.0, 32000.0, 50000.0, 28000.0);

        salaries.stream()
                .filter(sal -> sal >= 30000)
                .map(sal -> sal * 1.10)
                .forEach(System.out::println);
    }
}

