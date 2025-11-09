
import java.util.Scanner;

class FRUIT {
    private String name;
    private String color;
    private String taste;
    private int price;

    public FRUIT() {
        this("Unknown"); 
    }

    public FRUIT(String name) {
        this(name, "Not set");
    }
    public FRUIT(String name, String color) {
        this(name, color, "Not set", 0);
    }
    public FRUIT(String name, String color, String taste, int price) {
        this.name = name;
        this.color = color;
        this.taste = taste;
        this.price = price;
    }
    public void display() {
        System.out.println("------fruit details------");
        System.out.println("Name: " + name);
        System.out.println("Color: " + color);
        System.out.println("Taste: " + taste);
        System.out.println("Price: " + price);
        
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of fruits :  ");
        int n = sc.nextInt();
        sc.nextLine();

        FRUIT[] fruits = new FRUIT[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Choose constructor for Fruit " + (i + 1) + ":");
            System.out.println("1. Default constructor");
            System.out.println("2. One-argument constructor (name)");
            System.out.println("3. Two-argument constructor (name, color)");
            System.out.println("4. Four-argument constructor (name, color, taste, price)");
            System.out.print("Enter choice (1-4): ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    fruits[i] = new FRUIT();
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String name1 = sc.nextLine();
                    fruits[i] = new FRUIT(name1);
                    break;

                case 3:
                    System.out.print("Enter name: ");
                    String name2 = sc.nextLine();
                    System.out.print("Enter color: ");
                    String color2 = sc.nextLine();
                    fruits[i] = new FRUIT(name2, color2);
                    break;

                case 4:
                    System.out.print("Enter name: ");
                    String name3 = sc.nextLine();
                    System.out.print("Enter color: ");
                    String color3 = sc.nextLine();
                    System.out.print("Enter taste: ");
                    String taste3 = sc.nextLine();
                    System.out.print("Enter price: ");
                    int price3 = sc.nextInt();
                    sc.nextLine(); 
                    fruits[i] = new FRUIT(name3, color3, taste3, price3);
                    break;

                default:
                    System.out.println("Invalid choice!");
                    fruits[i] = new FRUIT();
            }
        }
        for (int i = 0; i < n; i++) {
            fruits[i].display();
        }
    }
}

