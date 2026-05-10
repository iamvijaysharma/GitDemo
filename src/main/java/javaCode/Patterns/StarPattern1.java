package main.java.javaCode.Patterns;
/*
 *
 **
 ***
 ****
 *****
*/
public class StarPattern1 {
    public static void main(String[] args) {
//        patter1();
        patter2();
    }
    public static void patter1(){
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void patter2(){
        for (int i = 5; i >=1 ; i--) {
            for (int j = 1; j <=i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
