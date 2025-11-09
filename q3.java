interface bike{
    void offers();
    default void details(){
        System.out.println("bike");
    };

}

interface scooty{
    void offers();
    default void details(){
        System.out.println("scooty");
    };
}
class buysomething implements bike,scooty{
    public void offers(){
        System.out.println("scooty is 1% less");
    }
    public void details(){
        bike.super.details();
        scooty.super.details();
    }
}
public class q3 {
    public static void main(String[] args) {
        buysomething b= new buysomething();
        b.details();
    }
}
