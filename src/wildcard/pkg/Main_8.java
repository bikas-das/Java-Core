package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;


public class Main_8 {

    static private void doStuff(List<? super Number> numList) {

        numList.add(10);
        numList.add(100L);
        numList.add(10.55);

        for (Object num : numList) {
            System.out.println(num);
        }

    }
    public static void main(String[] args) {

        List<Integer> intList = new ArrayList<>(List.of(1, 2, 3));
        List<Long> longList = new ArrayList<>(List.of(111L, 222L, 333L));
        List<String> strList = new ArrayList<>(List.of("one", "two", "three"));

        List<Number> numLists = new ArrayList<>();
        numLists.add(11);
        numLists.add(21L);
        numLists.add(31.6);

        doStuff(numLists);



//        doStuff(intList); wont work

//        doStuff(longList); will not work as a sibling....


    }
}
