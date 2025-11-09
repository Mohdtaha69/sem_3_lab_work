package bca;
import java.util.Scanner;
public class q4week6 {
    public static void main(String[] args) {
        Scanner s  = new Scanner(System.in);
        System.out.println("enter the number of element : ");
        int n = s.nextInt();
        int [] arr = new int[n];
        for(int i =0; i<n; i++){
            System.out.println("enter the "+(i+1) +" element: ");
            arr[i] = s.nextInt();
        }
        for(int i =0; i<n; i++) {
            System.out.print(arr[i] + " ");
        }
        int max = arr[0];
        int min = arr[0];
        for(int i =0; i<n; i++){
            if(arr[i]>max){
                max = arr[i];
            }
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("");
        System.out.println("max: "+max);
        System.out.println("min: "+ min);
    }
}
