package bca;
import java.util.Scanner;
public class q2w4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter three numbers: ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        if(a>=b && a>=c){
            System.out.println(a + " is largest");
        }
        else if(b>=a && b >= c){
            System.out.println(b + " is largest");
        }
        else{
            System.out.println(c+ " is largest");
        }
    }
}
