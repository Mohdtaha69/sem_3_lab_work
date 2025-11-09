
import java.util.Scanner;
public class Q1 {
    public static class Fruit{
    String name;
    String colour;
    int price;
    String taste;

        void print(){
        System.out.println("");
        System.out.println("Name : "+name);
        System.out.println("Colour : "+colour);
        System.out.println("Price per kg : "+price);
        System.out.println("Taste : "+taste);
        }
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    Fruit f[]=new Fruit[3];
    
    for(int i=0;i<3;i++){
        
    
        f[i]=new Fruit();
    
    System.out.print("Enter name of fruit "+(i+1)+" : ");
    f[i].name=sc.nextLine();
    
    System.out.print("Enter colour of "+f[i].name+" : ");
    f[i].colour=sc.nextLine();
    
    System.out.print("Enter taste of "+f[i].name+" : ");
    f[i].taste=sc.nextLine();
    
    System.out.print("Enter Price per kg of "+f[i].name+" : ");
    f[i].price=sc.nextInt();
    sc.nextLine();
    }
    for(int j=0;j<3;j++){
        f[j].print();
    }
    
    
    }
}
      

