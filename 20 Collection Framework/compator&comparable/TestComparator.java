package compator&comparable;

public import java.util.*;

class Student {
    int marks;
    String name;

    Student(int marks, String name) {
        this.marks = marks;
        this.name = name;
    }
}

class SortByName implements Comparator<Student> {
    public int compare(Student a, Student b) {
        return a.name.compareTo(b.name);   // sort by name
    }
}

public class TestComparator {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(90, "Rohan"));
        list.add(new Student(75, "Priya"));
        list.add(new Student(85, "Amit"));

        Collections.sort(list, new SortByName());  // custom sort

        for (Student s : list) {
            System.out.println(s.name + " - " + s.marks);
        }
    }
}
 
    

