package main.java.javaCode.StringCode;

public class DuplicateChar {
    public static void main(String[] args) {
        String s = "Automation Tester For Web";
        s = s.replaceAll(" ", "");
        s = s.toLowerCase();
        //256 can hold counts for each possible ASCII character.
        int count[] = new int[256];
        System.out.println(s);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            count[ch]++;
        }
        for (int i = 0; i < 256; i++) {
            if (count[i] > 1) {
                System.out.println((char) i + "=" + count[i]);
            }
        }
    }
}
