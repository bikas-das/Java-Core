package comparable.pkg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


class Studetnt_8th implements Comparable<Studetnt_8th> {
    String name;
    int marks;

    public Studetnt_8th(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Studetnt_8th o) {
        return this.marks - o.marks;
    }

    @Override
    public String toString() {
        return "Studetnt_8th{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

class Studetnt_9th extends Studetnt_8th {

    public Studetnt_9th(String name, int marks) {
        super(name, marks);
    }

    @Override
    public String toString() {
        return "Studetnt_9th{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

class Studetnt_10th extends Studetnt_8th {

    public Studetnt_10th(String name, int marks) {
        super(name, marks);
    }

    @Override
    public String toString() {
        return "Studetnt_10th{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

public class Main_2 {

    public static void main(String[] args) {
        List<Studetnt_8th> studenttList_8th = new ArrayList<>(Arrays.asList(new Studetnt_8th("ashok", 32),
                new Studetnt_8th("ambika", 90), new Studetnt_8th("rehman", 65)));

        Collections.sort(studenttList_8th);

        studenttList_8th.forEach(System.out::println);
        System.out.println("________________________");

        List<Studetnt_9th> studenttList_9th = new ArrayList<>(Arrays.asList(new Studetnt_9th("chhandd", 99),
                new Studetnt_9th("aaisharya", 13), new Studetnt_9th("afzal", 44)));

        Collections.sort(studenttList_9th);
        studenttList_9th.forEach(System.out::println);

        System.out.println("________________________");

        List<Studetnt_10th> studenttList_10th = new ArrayList<>(Arrays.asList(new Studetnt_10th("jack", 19),
                new Studetnt_10th("brow", 13), new Studetnt_10th("rehana", 95)));

        Collections.sort(studenttList_10th);
        studenttList_10th.forEach(System.out::println);
    }


}