package shallow.deep.pkg;

class NewChild{
    String childName;

    public NewChild(String childName) {
        this.childName = childName;
    }

    @Override
    public String toString() {
        return "NewChild{" +
                "childName='" + childName + '\'' +
                '}';
    }
}
class NewParent1 implements Cloneable {
    int id;
    String name;
    NewChild child;

    public NewParent1(int id, String name, NewChild child) {
        this.id = id;
        this.name = name;
        this.child = child;
    }

    @Override
    public String toString() {
        return "NewParent1{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", child=" + child +
                '}';
    }

    @Override
    public NewParent1 clone() {
        try {
            NewParent1 clone = (NewParent1) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
public class Test_3 {
    public static void main(String[] args) {
        NewParent1 p1 = new NewParent1(1, "ralph", new NewChild("child-boy"));
        NewParent1 p2 = p1.clone();

        displayUpdates(p1, p2);
        p2.id = 20;
        p2.name = "hari";
        p2.child.childName = "kautilya";
        System.out.println("after update");
        System.out.println("------------");
        displayUpdates(p1, p2);

    }

    private static void displayUpdates(NewParent1 p1, NewParent1 p2){
        System.out.println("p1: " + p1.toString());
        System.out.println("p2: " + p2.toString());
    }}