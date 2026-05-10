package main.java.javaCode.Numbers;

public class reverseNumber {
    public static void main(String[] args) {
        int n = 121, rem, rev = 0;
        while (n != 0) {
            rem = n % 10;
            rev = rev *10+ rem;
            n = n / 10;
        }
        System.out.println(rev);
    }
}
