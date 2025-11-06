package ans;

import java.util.*;

public class Q4_CalculateSum {
    public static double calculateSum(List<? extends Number> list) {
        double sum = 0.0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList(10, 20, 30);
        List<Double> doubleList = Arrays.asList(1.5, 2.5, 3.0);

        System.out.println("Sum (Integers): " + calculateSum(intList));
        System.out.println("Sum (Doubles): " + calculateSum(doubleList));
    }
}
