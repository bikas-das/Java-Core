package comparable.pkg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

interface SortStudent extends Comparable<SortStudent> {

}

class Studetnt_1st implements SortStudent {
    String name;
    int marks;

    public Studetnt_1st(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(SortStudent o) {
//        return this.marks - o.marks ;  oabal to access o.marks...
        return 0;
    }

    @Override
    public String toString() {
        return "Studetnt_1st{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }

}

class Studetnt_2nd implements SortStudent {
    String name;
    int marks;

    public Studetnt_2nd(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(SortStudent o) {
        return 0;
    }

    @Override
    public String toString() {
        return "Studetnt_2nd{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

class Studetnt_3rd implements SortStudent {
    String name;
    int marks;

    public Studetnt_3rd(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }


    @Override
    public int compareTo(SortStudent o) {
        return 0;
    }

    @Override
    public String toString() {
        return "Studetnt_3rd{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

public class Main_3 {

    public static void main(String[] args) {

        List<SortStudent> studenttList_1st = new ArrayList<>(Arrays.asList(new Studetnt_1st("ashok", 32),
                new Studetnt_1st("ambika", 90), new Studetnt_1st("rehman", 65)));

        Collections.sort(studenttList_1st);

        studenttList_1st.forEach(System.out::println);
    }
}
