package comparable.pkg;

import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Student o) {

        if (o.id != this.id) {
//          return this.id - o.id;
            return o.id - this.id;
        } else {
            return this.name.compareTo(o.name);
        }

    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

public class Main_1 {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>(Arrays.asList(new Student(10, "satya"),
                new Student(7, "jack"), new Student(7, "hasim")));

        Collections.sort(studentList);

        studentList.forEach(System.out::println);


        List<Integer> ls = new ArrayList<>();
        ls.add(44);
        ls.add(56);
        ls.add(7);
        ls.add(1);
        ls.add(99);

        Collections.sort(ls);
        System.out.println(ls);

    }
}
