package main.java.javaCode.StringCode;

import java.util.Map;
import java.util.TreeMap;

public class OccurrenceOfChar {
    //This will count of occurrence of each char in string
    public static void main(String[] args) {
        String s = "Automation Tester for web";
        s = s.toLowerCase();
        char ch[] = s.toCharArray();
        int count = 0;
        Map<Character, Integer> map = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }
            map.put(ch[i], count);
        }
        System.out.println(map);
    }
}
