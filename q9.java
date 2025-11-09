
class vehicle {
    void run(){
        System.out.println("run vehicle");
    }

}
class bike extends vehicle{
    void run(){
        System.out.println("bike run");
    }
}
class car extends vehicle{
    void run(){
        System.out.println("car run");
    }
}
public class q9 {
    public static void main(String[] args) {
    vehicle v1 = new bike();
    vehicle v2 = new car();
    v1.run();
    v2.run();
    }
}
