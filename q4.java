interface printer{
    void connect();
    default void details(){
        System.out.println("printer");
    }
}
interface scanner{
    void connect();
    default void details(){
        System.out.println("scanner");
    }
}
class mfm implements scanner,printer{
    @Override
    public void details() {
        scanner.super.details();
        printer.super.details();
    }

    @Override
    public void connect() {
        System.out.println("device connected");
    }
}
public class q4 {
    public static void main(String[] args) {
        mfm m = new mfm();
        m.details();
        m.connect();
    }
}
