package wildcard.pkg;

class Animal{
    void eat(){
        System.out.println("animal is eating...");
    }
}

class Dog extends Animal{
    @Override
    void eat() {
        System.out.println("dog is eating....");
    }
}
public class Main {



    public static void main(String[] args) {

    }
}
