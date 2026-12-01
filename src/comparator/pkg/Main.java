package comparator.pkg;

import java.util.*;

class SortByName implements Comparator<Student> {

    @Override
    public int compare(Student o1, Student o2) {
        return o1.name.compareTo(o2.name);
    }
}

class SortByMarks implements Comparator<Student>{

    @Override
    public int compare(Student o1, Student o2) {
        return o1.marks - o2.marks;
    }
}
class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>(Arrays.asList(new Student("grimmy", 87),
                new Student("mdha", 67), new Student("adi", 32)));

        Comparator<Student> sortByName = new SortByName();
        Collections.sort(studentList, sortByName);
        studentList.forEach(System.out::println);

        System.out.println("-------------------------");
        Comparator<Student> sortByMarks = new SortByMarks();
        Collections.sort(studentList, sortByMarks);
        studentList.forEach(System.out::println);
    }

}
