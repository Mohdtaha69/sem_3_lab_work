package bca;
import java.util.Scanner;
public class q1w4 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the number");
        int n = s.nextInt();
        if(n%2==0){
            System.out.println("the given number is even");
        }
        else{
            System.out.println("the given number is odd");
        }
    }

}
