interface device{
    void poweron();

}
interface smartdevice extends device{
    void connectwifi();

}
class smartphone implements smartdevice{
    @Override
    public void poweron() {
        System.out.println("power on: smartphone");
    }
    public void connectwifi(){
        System.out.println("wifi connected");
    }
}

public class q5 {
    public static void main(String[] args) {
        smartphone s = new smartphone();
        s.poweron();
        s.connectwifi();
    }
}
