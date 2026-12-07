package lambdas.pkg;

import java.util.function.Function;

public class Main_4 {
    public static void main(String[] args) {
        Function<Integer, Integer> add2 = x -> x + 2;
        Function<Integer, Integer> multiply3 = x -> x * 3;

        var res1 = add2.apply(3);
        System.out.println(res1);

//        var ans = multiply3.apply(add.apply(3));
//        System.out.println(ans);

        var res2 = multiply3.apply(res1);
        System.out.println(res2);

        Function<Integer, Integer> multiply10 = x -> x * 10;

        var res3 = multiply10.apply(res1);
        System.out.println(res3);

//        var data = add2.andThen(multiply3);
//        var newRes = data.apply(10);


        var newRes = add2.andThen(multiply3).apply(10);
        System.out.println(newRes);

        var newRes2 = add2.compose(multiply3).apply(10);
        System.out.println(newRes2);

        var newRes3 = multiply3.andThen(add2).apply(10);
        System.out.println(newRes3);




    }
}
