package shallow.deep.pkg;

import java.util.ArrayList;
import java.util.List;

class Address {
    String city;
    String zipCode;

    public Address(String city, String zipCode) {
        this.city = city;
        this.zipCode = zipCode;
    }

    //copy constructor for address (used during deep copy)

    public Address(Address other) {
        this.city = other.city;
        this.zipCode = other.zipCode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", zipCode='" + zipCode + '\'' +
                '}';
    }
}

class Person implements Cloneable {

    String name;                                       //immutable
    Address adddress;                                 // nested mutable custom object
    List<String> hobbies;                            // mutable collectoin

    public Person(String name, Address adddress, List<String> hobbies) {
        this.name = name;
        this.adddress = adddress;
        this.hobbies = hobbies;
    }


    @Override
    public Person clone() throws CloneNotSupportedException {
        return (Person) super.clone();
    }

    public Person(Person other) {
        this.name = other.name;
        this.adddress = other.adddress;
        this.hobbies = other.hobbies;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", adddress=" + adddress +
                ", hobbies=" + hobbies +
                '}';
    }
}

public class Main_2 {
    public static void main(String[] args) {

        List<String> initialHobbies = new ArrayList<>();
        initialHobbies.add("coding");
        initialHobbies.add("chess");

        Person originalPerson = new Person("Aarav", new Address("surat", "55401"), initialHobbies);

        // refeernce copy
        Person referencePerson = originalPerson;

        // shallow copy
        Person shallowCopy = null;
        try {
            shallowCopy = (Person) originalPerson.clone();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        //deep copy
        Person personDeepCopy = new Person(originalPerson);

        System.out.println("before modification");
        System.out.println("-------------------------------------");
        System.out.println("originalPerson: " + originalPerson);
        System.out.println("referencePerson: " + referencePerson);
        System.out.println("shallowCopy: " + shallowCopy);
        System.out.println("shallowCopy: " + personDeepCopy);

        // modify sshallow

        shallowCopy.name = "rohan";
        shallowCopy.adddress.city = "Ahmedabad";
        shallowCopy.hobbies.add("cricket");

        System.out.println("after modification off shallow copy");
        System.out.println("-------------------------------------");
        System.out.println("originalPerson: " + originalPerson);
        System.out.println("shallowCopy: " + shallowCopy);
        System.out.println("deep copy: " + personDeepCopy);

        // modify deep

        personDeepCopy.name = "Vikram";
        personDeepCopy.adddress.city = "Mumbai";
        personDeepCopy.hobbies.add("Reading");

        System.out.println("after modification off deep copy");
        System.out.println("-------------------------------------");
        System.out.println("originalPerson: " + originalPerson);
        System.out.println("shallowCopy: " + shallowCopy);
        System.out.println("deep copy: " + personDeepCopy);

        System.out.println("\n=== MEMORY REFERENCE CHECKS ===");
        System.out.println("-------------------------------------");
        System.out.println("originalPerson == referencePerson:           " + (originalPerson == referencePerson)); // true
        System.out.println("originalPerson == shallowCopy:               " + (originalPerson == shallowCopy));   // false
        System.out.println("originalPerson.adddress == shallowCopy.adddress :  " + (originalPerson.adddress == shallowCopy.adddress)); // true (Shared!)
        System.out.println("originalPerson.adddress == personDeepCopy.adddress:    " + (originalPerson.adddress == personDeepCopy.adddress));    // false (Separate!)

    }
}
