
import java.util.*;
import java.util.function.*;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentFilter {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Riya", 82.5),
            new Student("Aman", 68.0),
            new Student("Sia", 91.0)
        );

        Predicate<Student> highScorer = s -> s.grade > 75;
        Consumer<Student> display = s -> 
            System.out.println(s.name + " scored " + s.grade + "%");

        students.stream()
                .filter(highScorer)
                .forEach(display);
    }
}
