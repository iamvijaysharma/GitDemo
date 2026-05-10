package main.java.javaCode.StringCode;

public class RemoveSpecialChar {
    public static void main(String[] args) {
        String s="Hello@ this$ is java#";
        String res=s.replaceAll("[^a-zA-Z0-9 ]","");
        System.out.println(res);
    }
}
