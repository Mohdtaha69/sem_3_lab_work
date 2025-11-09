package bca;
import java.util.Scanner;
public class q9w5 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the number: ");
        int n = s.nextInt();
        int x = n;
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n = n / 10;
        }
        if(rev==x){
            System.out.println("yes its a palindrome");
        }
        else {
            System.out.println("no it's not a palindrome");
        }
    }

}
