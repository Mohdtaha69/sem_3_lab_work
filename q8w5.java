package bca;
import java.util.Scanner;
public class q8w5 {
    public static void main(String[] arg) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the number : ");
        int n = s.nextInt();
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n = n / 10;
        }
        System.out.println("reverse is " + rev);
    }

}
