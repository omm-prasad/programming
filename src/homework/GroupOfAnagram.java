package homework;

import java.util.Arrays;
import java.util.HashMap;

public class GroupOfAnagram {
    public static void main(String[] args) {

        String s[] = {"sipu", "pius", "uisp", "kunu", "uknu", "naga"};

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length; i++) {

            char ch[] = s[i].toCharArray();
            Arrays.sort(ch);

            String key = new String(ch);

            if (!map.containsKey(key)) {
                map.put(key, 1);
            } else {
                map.put(key, map.get(key) + 1);
            }
        }

        System.out.println(map);
    }
}