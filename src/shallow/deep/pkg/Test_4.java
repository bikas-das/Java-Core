package shallow.deep.pkg;
class NewChild11 {
    String childName;

    public NewChild11(String childName) {
        this.childName = childName;
    }

    @Override
    public String toString() {
        return "NewChild11{" +
                "childName='" + childName + '\'' +
                '}';
    }
}
class NewParent11 implements Cloneable {
    int id;
    String name;
    NewChild11 child;

    public NewParent11(int id, String name, NewChild11 child) {
        this.id = id;
        this.name = name;
        this.child = child;
    }

    public NewParent11(NewParent11 parent) {
        this.id = parent.id;
        this.name = parent.name;
        this.child = new NewChild11(parent.child.childName);
    }



    @Override
    public String toString() {
        return "NewParent11{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", child=" + child +
                '}';
    }

    @Override
    public NewParent11 clone() {
        try {
            NewParent11 clone = (NewParent11) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
public class Test_4 {
    public static void main(String[] args) {
        NewParent11 p1 = new NewParent11(1, "ralph", new NewChild11("baby-boy"));

//        NewParent11 p2 = p1.clone();

        NewParent11 p2 = new NewParent11(p1);

        displayUpdates(p1, p2);
        p2.id = 20;
        p2.name = "hari";
        p2.child.childName = "golu";
        System.out.println("after update");
        System.out.println("------------");
        displayUpdates(p1, p2);

    }

    private static void displayUpdates(NewParent11 p1, NewParent11 p2){
        System.out.println("p1: " + p1.toString());
        System.out.println("p2: " + p2.toString());
    }}