package bca;

import java.util.Scanner;

public class sort {
    public static void sorted(int[] arr,int low,int high){
        int n = arr.length;
        int p = high;
        for(int i =0; i<n; i++){
            if(arr[p]<arr[i]){
                int t= arr[p];
                arr[p] = arr[i];
                arr[i]= t;
            }

        }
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
        sorted(arr,0,arr.length);
        //printing
        for(int i = 0 ; i<n; i++){
            System.out.print(arr[i]+" ");
        }


    }
}
