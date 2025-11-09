package bca;
import java.util.Scanner;
public class q11w5 {
    public static void main(String[] arg){
        int n = 5;
        for(int i =0; i<n; i++){

            if (i<= (n/2)){
                for(int j=n-1-i; j>0; j--){
                    System.out.print(" ");
                }
                for(int k = 0; k<n/2; k++){
                    System.out.print("*");
                }
                System.out.println(" ");
            }
        }
    }

}
