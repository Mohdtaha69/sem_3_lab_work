package bca;
import java.util.Scanner;
public class q5w5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value of n ");
        int n = s.nextInt();
        int sum =0;
       while(n>0){
           sum = sum +n%10;
           n = n/10;
       }
        System.out.println("sum is " + sum );
    }
}
