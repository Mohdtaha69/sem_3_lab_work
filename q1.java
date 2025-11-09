interface account{
    void deposit(int x);
    void withdrawl(int x);
    static void aboutbank(){
        System.out.println("bank of india");
    }
    default void takeloan(int x){
        System.out.println("loan taken: "+ x);
    }

}
class saving implements account{
    public void deposit(int x){
        System.out.println("acocunt deposit: "+ x);
    }
    public void withdrawl(int x){
        System.out.println("amnount withdrawl: "+ x);
    }

    @Override
    public void takeloan(int x) {
        account.super.takeloan(x);
    }
}

class current implements account{
    public void deposit(int x){
        System.out.println("acocunt deposit: "+ x);
    }
    public void withdrawl(int x){
        System.out.println("amnount withdrawl: "+ x);
    }
}
public class q1 {
    public static void main(String[] args) {
        current c= new current();
        saving s = new saving();
        c.withdrawl(500000);
        c.deposit(50000);
        s.deposit(5000010);
        s.withdrawl(400000);
        s.takeloan(3000);
    }
}
