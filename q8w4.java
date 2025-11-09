package bca;
import java.util.Scanner;

public class q8w4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the  number : ");
        int a = s.nextInt();
        int sum =0;
        for(int i =2; i<=a; i++){
            if(i%2==0){
                sum = sum + i;
            }
            else{
                continue;
            }
        }
        System.out.println(sum);
    }
}
