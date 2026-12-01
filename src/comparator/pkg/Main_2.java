package comparator.pkg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Student1 {
    String name;
    int marks;

    public Student1(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student1{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

public class Main_2 {
    public static void main(String[] args) {
        List<Student1> studentList = new ArrayList<>(Arrays.asList(new Student1("ramesh", 87),
                new Student1("prashanna", 97), new Student1("adi", 32)));

        Collections.sort(studentList, (s1, s2) -> s1.name.compareTo(s2.name));
        studentList.forEach(System.out::println);

        System.out.println("___________________");
        Collections.sort(studentList, (s1, s2) -> s1.marks - s2.marks);
        studentList.forEach(System.out::println);
    }
}
