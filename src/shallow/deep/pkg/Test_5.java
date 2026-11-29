package shallow.deep.pkg;

class NewChild10 implements Cloneable{
    String childName;

    public NewChild10(String childName) {
        this.childName = childName;
    }

    @Override
    public String toString() {
        return "NewChild10{" +
                "childName='" + childName + '\'' +
                '}';
    }


    @Override
    public NewChild10 clone() {
        try {
            NewChild10 clone = (NewChild10) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
class NewParent10 implements Cloneable {
    int id;
    String name;
    NewChild10 child;

    public NewParent10(int id, String name, NewChild10 child) {
        this.id = id;
        this.name = name;
        this.child = child;
    }

//    public NewParent10(NewParent10 parent) {
//        this.id = parent.id;
//        this.name = parent.name;
//        this.child = new NewChild10(parent.child.childName);
//    }

    @Override
    public String toString() {
        return "NewParent10{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", child=" + child +
                '}';
    }

    @Override
    public NewParent10 clone() {
        try {
            NewParent10 clone = (NewParent10) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
             clone.child = this.child.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
public class Test_5 {
    public static void main(String[] args) {
        NewParent10 p1 = new NewParent10(1, "ralph", new NewChild10("baby-boy"));

//        NewParent10 p2 = new NewParent10(p1);

         NewParent10 p2 = p1.clone();

        displayUpdates(p1, p2);
        p2.id = 20;
        p2.name = "hari";
        p2.child.childName = "sudesh";
        System.out.println("after update");
        System.out.println("------------");
        displayUpdates(p1, p2);

    }

    private static void displayUpdates(NewParent10 p1, NewParent10 p2){
        System.out.println("p1: " + p1.toString());
        System.out.println("p2: " + p2.toString());
    }}