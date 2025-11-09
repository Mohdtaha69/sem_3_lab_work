package bca;
import java.util.Scanner;

public class q2w7 {
    public static void sort(int []arr){
        int n = arr.length;
        for(int i =0 ; i<n; i++){
            for(int j=0; j<n-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int t = arr[j];
                    arr[j] = arr[ j+1];
                    arr[j+1] = t;
                }
            }
        }
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.println("enter the size of array: ");
        n = s.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the element");
        for(int i =0 ; i<n; i++){
            arr[i] = s.nextInt();
        }
        for(int i =0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("");
        sort(arr);
        for(int i =0 ;i<n; i++){
            System.out.print(arr[i]+ " ");
        }

    }
}
