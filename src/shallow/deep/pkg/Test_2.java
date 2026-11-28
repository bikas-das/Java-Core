package shallow.deep.pkg;

class NewParent implements Cloneable {
    int id;
    String name;

    public NewParent(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "NewParent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public NewParent clone() {
        try {
            NewParent clone = (NewParent) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
public class Test_2 {
    public static void main(String[] args) {
        NewParent p1 = new NewParent(1, "adam");
        NewParent p2 = p1.clone();

        displayUpdates(p1, p2);
        p2.id = 20;
        p2.name = "ram";
        System.out.println("after update");
        System.out.println("------------");
        displayUpdates(p1, p2);

    }

    private static void displayUpdates(NewParent p1, NewParent p2){
        System.out.println("p1: " + p1.toString());
        System.out.println("p2: " + p2.toString());
    }}
