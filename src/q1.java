
import java.util.*;

public class q1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        // add() method
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");

        // add(index, element)
        students.add(1, "David");

        // remove()
        students.remove("Charlie");

        // contains()
        System.out.println("Contains Alice? " + students.contains("Alice"));

        // size()
        System.out.println("Total students: " + students.size());

        // Display list
        System.out.println("Student List: " + students);
    }
}
