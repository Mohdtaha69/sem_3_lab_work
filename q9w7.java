package bca;
import java.util.Scanner;
public class q9w7 {
    public static void sort(int [] arr){
        int n = arr.length;

    }
    public static void main(String[] args) {
        System.out.println("enter the number of elements: ");
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i<n; i++){
            System.out.println("enter the "+(i+1)+ " element");
            arr[i]= s.nextInt();
        }

        // sorting call;
        sort(arr);
        //printing
        for(int i = 0 ; i<n; i++){
            System.out.print(arr[i]+" ");
        }


    }
}
