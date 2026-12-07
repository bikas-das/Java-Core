package lambdas.pkg;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;




public class Main_2 {
    public static void main(String[] args) {

        // Function
        Function<Integer, Integer> square = x -> x * x;
        var res = square.apply(10);
        System.out.println(res);

        //Consumer
        Consumer<String> print = x -> System.out.println(x);
        print.accept("Hello from lambdas...");

        //Supplier
        Supplier<Double> randomValue = () -> Math.random();
        var res2 = randomValue.get();
        System.out.println(res2);

        //Predicate
        Predicate<Integer> isEven = x -> x % 2 == 0;
        var res3 = isEven.test(10);
        System.out.println(res3);

        System.out.println("-----------------");
        //Iterable
        List<Integer> ls = new ArrayList<>(List.of(1,2,3,4,5,6));
//        ls.forEach(x -> System.out.println(x));
        ls.forEach(System.out::println);


    }
}
