package bca;
import java.util.Scanner;
public class q4w4 {
    public static void main(String[] args) {
        Scanner s =  new Scanner(System.in);
        System.out.println("enter the number: ");
        int n = s.nextInt();
        int sum =0;
        for(int i =1; i<=n; i++){
            sum = sum +i;
        }
        System.out.println(sum);
    }
}
