package ans;

import java.util.*;

class Employee implements Comparable<Employee> {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Compare by salary in descending order
    @Override
    public int compareTo(Employee e) {
        // Descending: higher salary comes first
        return Double.compare(e.salary, this.salary);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class q5_ComparableExample {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Alice", 50000));
        list.add(new Employee(2, "Bob", 75000));
        list.add(new Employee(3, "Charlie", 60000));

        // Sorting using Comparable (natural ordering)
        Collections.sort(list);

        System.out.println("Sorted by salary (descending) using Comparable:");
        for (Employee e : list) {
            System.out.println(e);
        }
    }
}

