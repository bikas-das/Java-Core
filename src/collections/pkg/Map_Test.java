package collections.pkg;

import java.util.HashMap;
import java.util.Map;

public class Map_Test {
    public static void main(String[] args) {
        Map<Character, String> mapStr = new HashMap<>();
        mapStr.put('a', "apple");
        mapStr.put('b', "banana");
        mapStr.put('c', "cat");
        mapStr.put('d', "dog");
        mapStr.put('e', "elephant");

        System.out.println(mapStr);

        for (Map.Entry<Character, String> mapData : mapStr.entrySet()) {
            System.out.println(mapData.getKey() + " : " + mapData.getValue());
        }

        System.out.println(mapStr.keySet());
        System.out.println(mapStr.values());
        System.out.println(mapStr.entrySet());

        System.out.println(mapStr.containsKey('c'));
        System.out.println(mapStr.containsValue("cat"));
        System.out.println(mapStr.isEmpty());
        System.out.println(mapStr.get('2'));
        System.out.println(mapStr.get('c'));
        System.out.println(mapStr.remove('b'));
        System.out.println(mapStr);
    }
}
