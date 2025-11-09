package bca;
import java.util.Scanner;

public class q9w4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the  year : ");
        int a = s.nextInt();
        if(a%4==0 && a%100!=0){
            System.out.println("leap");
        }
        else if (a % 400 == 0) {
            System.out.println("leap");
        }
        else{
            System.out.println("not a leap year");
        }
    }
}
