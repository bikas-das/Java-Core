package lambdas.pkg;

import java.util.List;
import java.util.function.IntFunction;
import java.util.stream.IntStream;

public class Main_3 {

    public static void main(String[] args) {
        IntFunction<String> formatter = id -> "your is is : " + id;

        String res = formatter.apply(103);
        System.out.println(res);
        System.out.println("----------------");

        List<String> labels = IntStream.range(1, 5).mapToObj( i -> "Items : " + i).toList();
        System.out.println(labels);
    }
}
