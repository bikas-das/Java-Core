package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

class Animal4 {

    void eat() {
        System.out.println("animal is eating...");
    }
}

class Dog4 extends Animal4 {
    @Override
    void eat() {
        System.out.println("dog is eating....");
    }
}


public class Main_5 {

    private static List<Animal4> animals = new ArrayList<>();

    private static List<Dog4> dogs = new ArrayList<>();

    private static void getData(List<? super Animal4> animals) {

        animals.add(new Animal4());
        animals.add(new Dog4()); // basically one can add all using this super but cant send all children list

//        simpel reading is not allowed...
//        for (Animal4 animal : animals) {
//            animal.eat();
//        }

        // read using object

        for (Object obj : animals) {
            Animal4 an = (Animal4) obj;
            an.eat();
        }


    }

    public static void main(String[] args) {
        animals.add(new Animal4());
        animals.add(new Animal4());
        animals.add(new Animal4());
        getData(animals);

        dogs.add(new Dog4());
        dogs.add(new Dog4());
        dogs.add(new Dog4());
//      getData(dogs);  cant send now it is allowed animal and parent sitting above it no children allowed
    }
}
