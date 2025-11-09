package bca;
import java.util.Scanner;
public class q3w5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value of n ");
        int n = s.nextInt();
        for(int i =1; i<=n;i++){
            for(int k=n-1-i; k>=0; k--){
                System.out.print(" ");
            }
            for(int j =1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println("");
        }
    }
}
