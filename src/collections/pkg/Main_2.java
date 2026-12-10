package collections.pkg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main_2 {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        Iterator<Integer> itr = list.iterator();

        while (itr.hasNext()) {

            int value = itr.next();
            if (value == 3) {
                list.remove(value);
            }
            System.out.println(value);
        }
    }
}
