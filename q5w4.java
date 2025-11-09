package bca;
import java.util.Scanner;
public class q5w4 {
    public static void main(String[] args) {
        Scanner s =  new Scanner(System.in);
        System.out.println("enter the number: ");
        int n = s.nextInt();
        while(n>2){
            System.out.println(n/2);
            n = n/2;
        }
    }
}
