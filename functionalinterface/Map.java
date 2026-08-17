package functionalinterface;
import java.util.*;
public class Map{
    int id;
    String name;
    int marks;

    Map(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

class MapObj {
    public static void main(String[] args) {

        List<Map> students = List.of(
                new Map(1, "Rahul", 85),
                new Map(2, "Aman", 78),
                new Map(3, "Priya", 92),
                new Map(4, "Neha", 88)
        );

        // Extract only names using map()
        List<String> names = students.stream()
                .map(s -> s.name)
                .toList();

        System.out.println("Student Names: " + names);
    }

    @Override
    public String toString() {
        return "MapObj []";
    }
}

