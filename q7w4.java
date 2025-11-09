package bca;
import java.util.Scanner;

public class q7w4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the four numbers : ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        int d = s.nextInt();
        if(a<=b && a<=c && a<=d ){
            System.out.println(a + " is smallest of all");
        }
        else if(b<=c && b<=a && b<=d ){
            System.out.println(b + " is smallest of all");
        }
        else if(c<=b && c<=a && c<=d ){
            System.out.println(c + " is smallest of all");
        }
        else{
            System.out.println(d +" is smallest of all ");
        }
    }
}
// using array method or math.min is better actually
