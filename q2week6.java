package bca;
import java.util.Scanner;
public class q2week6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the  number: ");
        int n = s.nextInt();
        boolean isprime  = true;
        for(int i =2; i<n; i++){
            if(n%i==0){
                isprime = false;
            }
        }
        if(isprime){
            System.out.println("it is a prime number");
        }
        else {
            System.out.println("it is not a prime");
        }
    }
}
