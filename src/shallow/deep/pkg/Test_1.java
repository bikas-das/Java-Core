package shallow.deep.pkg;


class Parent {
  int id;
  String name;

    public Parent(int id, String name) {
        this.id = id;
        this.name = name;

    }

    @Override
    public String toString() {
        return "Parent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

public class Test_1 {
    public static void main(String[] args) {

        Parent p1 = new Parent(1, "symond");
        Parent p2 = p1;

        displayUpdates(p1, p2);
        p2.id = 10;
        p2.name = "Jigar";
        displayUpdates(p1, p2);

    }

    private static void displayUpdates(Parent p1, Parent p2){
        System.out.println("p1: " + p1.toString());
        System.out.println("p2: " + p2.toString());
    }
}
