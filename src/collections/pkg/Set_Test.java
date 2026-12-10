package collections.pkg;

import java.util.*;

public class Set_Test {

    public static void main(String[] args) {
        Set<Integer> nums = new HashSet<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);

        System.out.println(nums);
        var a = nums.add(10);
        System.out.println(a);
        System.out.println(nums);
        var b = nums.remove(10);
        System.out.println(b);
        System.out.println(nums);

        System.out.println(nums.contains(30));
        System.out.println(nums.isEmpty());

        Object obj[] = nums.toArray();
        for (Object data : obj) {
            System.out.println(data);
        }

        nums.addAll(List.of(11, 22, 44));
        System.out.println(nums);

        System.out.println(nums.containsAll(Set.of(1, 2, 3)));
        System.out.println(nums.containsAll(Set.of(10, 20, 44)));

        nums.removeAll(List.of(11, 44));
        System.out.println(nums);

        nums.retainAll(List.of(10, 22));
        System.out.println(nums);
        System.out.println(nums.size());
        nums.clear();
        System.out.println(nums);

    }
}
