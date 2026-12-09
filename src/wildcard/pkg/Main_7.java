package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

public class Main_7 {

    static private void doStuff(List<? extends Number> numList) {
        for (Number num : numList) {
            System.out.println(num);
//            numList.add(45); cant add
        }
    }

    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>(List.of(1, 2, 3));
        List<Long> longList = new ArrayList<>(List.of(111L, 222L, 333L));
        List<String> strList = new ArrayList<>(List.of("one", "two", "three"));

        doStuff(intList);
//      doStuff(longList); No with integer or others

        doStuff(longList);

    }
}
