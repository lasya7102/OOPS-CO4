package ans;

import java.util.*;

class employee {
    int id;
    String name;
    double salary;

    employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

// Separate comparator class
class SalaryComparator implements Comparator<employee> {
    @Override
    public int compare(employee e1, employee e2) {
        // Descending order by salary
        return Double.compare(e2.salary, e1.salary);
    }
}

public class q5_ComparatorExample {
    public static void main(String[] args) {
        List<employee> list = new ArrayList<>();
        list.add(new employee(1, "Alice", 50000));
        list.add(new employee(2, "Bob", 75000));
        list.add(new employee(3, "Charlie", 60000));

        // Sorting using Comparator (custom order)
        Collections.sort(list, new SalaryComparator());

        System.out.println("Sorted by salary (descending) using Comparator:");
        for (employee e : list) {
            System.out.println(e);
        }
    }
}
