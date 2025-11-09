
import java.util.Scanner;
class Fruit{
    private String name;
    private String colour;
    private String taste;
    private int price;
    Fruit(String name, String colour,String taste,int price){
        this.name=name;
        this.colour=colour;
        this.price=price;
        this.taste=taste;
    }
     void display(){
        System.out.println("-----Fruit details----");
        System.out.println("Name : "+name);
        System.out.println("Colour : "+colour);
        System.out.println("price per kg : "+price);
        System.out.println("taste : "+taste);
    }
}
public class Q3 {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number of fruits : ");
        int n=sc.nextInt();
        sc.nextLine();
        Fruit f[]=new Fruit[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter name of fruit "+(i+1)+": ");
            String name=sc.nextLine();
            System.out.print("Enter colour : ");
            String colour=sc.nextLine();
            System.out.print("Enter price per kg : ");
            int price=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter taste : ");
            String taste=sc.nextLine();
            f[i]= new Fruit(name,colour,taste,price);
        }
        for(int i=0;i<n;i++){
            f[i].display();;
        }
    }    

}
