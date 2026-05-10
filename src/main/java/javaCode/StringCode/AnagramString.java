package main.java.javaCode.StringCode;

import java.util.Arrays;

public class AnagramString {
    public static void main(String[] args) {
        String s1="triangle";
        String s2="integral";
        if(anagram(s1,s2)){
            System.out.println("Anagram");
        }else {
            System.out.println("Not an Anagram");
        }

    }
    public static boolean anagram(String s1,String s2){
        //convert string into lowercase
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        //compare the length of both string
        if(s1.length()!=s2.length()){
            return false;
        }
        //convert int character array
        char ch1[]=s1.toCharArray();
        char ch2[]=s2.toCharArray();
        //sort the both character array
        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1,ch2);
    }
}
