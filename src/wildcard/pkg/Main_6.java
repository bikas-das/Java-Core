package wildcard.pkg;

import java.util.ArrayList;
import java.util.List;

public class Main_6 {

    static private void doStuff(List<? extends Object> numList) {
        for (Object obj : numList) {
            if (obj instanceof String) {

                String str = (String) obj;
                System.out.println(str);
            } else if(obj instanceof Integer) {
                int num = (int) obj;
                System.out.println(num);
            } else {
                long num = (long) obj;
                System.out.println(num);
            }
        }
    }


    public static void main(String[] args) {

        List<Integer> intList = new ArrayList<>(List.of(1, 2, 3));
        List<Long> longList = new ArrayList<>(List.of(111L, 222L, 333L));
        List<String> strList = new ArrayList<>(List.of("one", "two", "three"));

        doStuff(intList);
//      doStuff(longList); No with integer or others
        doStuff(longList); // works fine

        doStuff(strList);


    }
}
