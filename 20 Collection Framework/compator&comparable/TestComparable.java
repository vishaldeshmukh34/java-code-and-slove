import java.util.*;

class Student implements Comparable<Student> {
    int marks;
    String name;

    Student(int marks, String name) {
        this.marks = marks;
        this.name = name;
    }

    public int compareTo(Student s) {
        return this.marks - s.marks;   // sort by marks
    }
}

public class TestComparable {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(90, "Rohan"));
        list.add(new Student(75, "Priya"));
        list.add(new Student(85, "Amit"));

        Collections.sort(list);   // uses compareTo()

        for (Student s : list) {
            System.out.println(s.name + " - " + s.marks);
        }
    }
}
