package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

class Animal3 {
    void eat() {
        System.out.println("animal is eating...");
    }
}

class Dog3 extends Animal3 {
    @Override
    void eat() {
        System.out.println("dog is eating....");
    }
}


public class Main_4 {
    private static List<Animal3> animals = new ArrayList<>();

    private static List<Dog3> dogs = new ArrayList<>();

    private static void getData(List<? extends Animal3> animals) {
        for (Animal3 animal : animals) {
              animal.eat();
        }
    }

    public static void main(String[] args) {
        animals.add(new Animal3());
        animals.add(new Animal3());
        animals.add(new Animal3());
        getData(animals);

        dogs.add(new Dog3());
        dogs.add(new Dog3());
        dogs.add(new Dog3());
        getData(dogs);
    }
}
