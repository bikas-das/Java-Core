package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

class Animal1 {
    void eat() {
        System.out.println("animal is eating...");
    }
}

class Dog1 extends Animal1 {
    @Override
    void eat() {
        System.out.println("dog is eating....");
    }
}



public class Main_2 {
    private static List<Dog1> animals = new ArrayList<>();

    private static void getData(List<Dog1> dogs) {
        for (Dog1 animal : dogs) {
            animal.eat();
        }
    }
    public static void main(String[] args) {

        animals.add(new Dog1());
        animals.add(new Dog1());
        animals.add(new Dog1());
        getData(animals);

        // will not work...

//        animals.add(new Animal1());
//        animals.add(new Animal1());
//        animals.add(new Animal1());
//        getData(animals);

    }
}
