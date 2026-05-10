package main.java.javaCode.StringCode;

public class StringToInteger {
    public static void main(String[] args) {
        String s= "1234";
        int n = 100;
        char ch='a';
        char c='b';
        try{
            //String to Integer
            int s1=Integer.parseInt(s);
            System.out.println(s1);
            int s2=Integer.valueOf(s);
            System.out.println(s2);

            //Integer to String
            String n1=Integer.toString(n);
            System.out.println(n1);

            //Char to Integer
            int myChar =(int)ch;
            System.out.println(myChar);

            //char to String
            String cs=String.valueOf(c);
            String cs1=Character.toString(c);
            System.out.println(cs1);
            System.out.println(cs);
        }catch (NumberFormatException e){
            System.out.println("Number format Exception caught");
        }
    }
}
