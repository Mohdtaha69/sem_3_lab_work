package bca;
import java.util.Scanner;

public class q1w7 {
    public static int binary_search(int []arr,int ll, int ul, int n){
        if(ll>ul){
            return -1;
        }
        int mid  = (ul+ll)/2;
        if(arr[mid]==n){
            return mid;
        }
        else if(n>arr[mid]){
            return binary_search(arr,mid+1,ul,n);
        }
        else{
            return binary_search(arr,ll,mid-1,n);
        }
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.println("enter the size of array: ");
        n = s.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the element in sorted form");
        for(int i =0 ; i<n; i++){
            arr[i] = s.nextInt();
        }
        for(int i =0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("enter the number you want to search");
        int x = s.nextInt();
        int a = binary_search(arr,0,n,x);
        if(a==-1){
            System.out.println("element not found");
        }
        else{
            System.out.println("element found at  "+ (a+1));
        }
    }
}
