package main.java.javaCode.Array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DuplicateValueInArray {
    public static void main(String[] args) {
        int num[]={2,3,4,2,3};
        duplicate(num);
        removeDuplicate(num);
    }
    //Find the duplicate in Array
    public static void duplicate(int a[]){
        HashSet<Integer> seen= new HashSet<>();
        HashSet<Integer> duplicate= new HashSet<>();
        for(int ar:a)
        {
            if(!seen.add(ar)){
                duplicate.add(ar);
            }
        }
        System.out.println(duplicate);
    }
    //Remove duplicate from Array
    public static void removeDuplicate(int a[]){
        Set<Integer>li=new HashSet<>();
        for (int rem:a){
            li.add(rem);
        }
        System.out.println(li);
    }
}
