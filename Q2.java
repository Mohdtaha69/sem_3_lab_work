
import java.util.Scanner;

    class Fruit{
        private String name;
        private String color;
        private int price;
        private String taste;
    public void setdetails(String name,String color,String taste, int price){
        this.name=name; 
        this.color=color;
        this.price=price;
        this.taste=taste;
    }
    void display(){
        System.out.println("-----Fruit details----");
        System.out.println("Name : "+name);
        System.out.println("Colour : "+color);
        System.out.println("price per kg : "+price);
        System.out.println("taste : "+taste);
    }
    }
public class Q2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.print("Enter number of fruits : ");
        int n=sc.nextInt();
        sc.nextLine();
        Fruit f[]=new Fruit [n];
        for(int i=0;i<n;i++){
            f[i]=new Fruit();
            System.out.print("Enter name of fruit "+(i+1)+": ");
            String name=sc.nextLine();
            System.out.print("Enter colour : ");
            String color=sc.nextLine();
            System.out.print("Enter price per kg : ");
            int price=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter taste : ");
            String taste=sc.nextLine();
            
            f[i].setdetails(name, color, taste, price);   
        }
        for(int i=0;i<n;i++){
            f[i].display();
        }
    }
    

}
