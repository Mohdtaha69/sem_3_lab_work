package bca;
import java.util.Scanner;
public class q5w7 {
    public static int factorial(int n){
        if(n<0){
            return 0;
        }
        if(n==0||n==1){
            return 1;
        }

            return n* factorial(n-1);

    }

    public static void main(String[] args) {
        System.out.println("enter a number: ");
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int fact = factorial(n);
        if(fact==0){
            System.out.println("factorial not desifne");
        }
        else{
            System.out.println("factorial is "+ fact);
        }
        
    }

}
