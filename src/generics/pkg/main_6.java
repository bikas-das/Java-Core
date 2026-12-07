package generics.pkg;

class Animal {
    void eat() {

    }
}

interface Flyable {
    default void fly() {

    }
}

class Dog extends Animal {

}

class Bird extends Animal implements Flyable {
    @Override
    public void fly() {
        System.out.println("bird is flying....");
    }
}

class StrangeAnimal<T extends Animal & Flyable> {

    T data;


}

public class main_6 {
    public static void main(String[] args) {
//         StrangeAnimal<Dog> b2 = new StrangeAnimal<>();
        StrangeAnimal<Bird> b1 = new StrangeAnimal<>();


    }
}

