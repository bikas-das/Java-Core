package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

class Animal {
    void eat() {
        System.out.println("animal is eating...");
    }
}

class Dog extends Animal {
    @Override
    void eat() {
        System.out.println("dog is eating....");
    }
}

public class Main {

    private static List<Animal> animals = new ArrayList<>();

    private static List<Dog> dogs = new ArrayList<>();


    private static void getData(List<Animal> animals) {
        for (Animal animal : animals) {
            animal.eat();
        }
    }


    public static void main(String[] args) {
        animals.add(new Animal());
        animals.add(new Animal());
        animals.add(new Animal());
        getData(animals);

        animals.add(new Dog());
        animals.add(new Dog());
        animals.add(new Dog());
        getData(animals);

        dogs.add(new Dog());
        dogs.add(new Dog());
        dogs.add(new Dog());


//        getData(dogs); // it will not work... though dog is laos an animal but list loop will reject

    }
}
