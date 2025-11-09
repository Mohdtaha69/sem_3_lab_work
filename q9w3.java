package bca;
import java.util.Scanner;
public class q9w3 {
    public static void main(String[] arg){
        Scanner s  = new Scanner(System.in);
        System.out.println("enter the dividend and divisor respectively: ");
        int dividend = s.nextInt();
        int divisor = s.nextInt();
        int q =dividend/ divisor;
        int r = dividend % divisor;
        System.out.println("q = "+ q);
        System.out.println("r = "+ r);
    }

}
