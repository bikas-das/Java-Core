package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

class Animal2 {
    void eat() {
        System.out.println("animal is eating...");
    }
}

class Dog2 extends Animal2 {
    @Override
    void eat() {
        System.out.println("dog is eating....");
    }
}

public class Main_3 {
    private static List<Animal2> animals = new ArrayList<>();

    private static List<Dog2> dogs = new ArrayList<>();


//    private static void getData(List<Animal2> animals) {
//       for (Animal animal : animals) {
//            animal.eat();
//        }
//    }

    private static void getData(List<?> animals) {
        for (Object animal : animals) {
            System.out.println(animal.getClass().getName());
            System.out.println("------------------------");
            Animal2 data = (Animal2) animal;
            data.eat();
        }
    }

    public static void main(String[] args) {
        animals.add(new Animal2());
        animals.add(new Animal2());
        animals.add(new Animal2());
        getData(animals);

        dogs.add(new Dog2());
        dogs.add(new Dog2());
        dogs.add(new Dog2());
        getData(dogs);


    }
}
