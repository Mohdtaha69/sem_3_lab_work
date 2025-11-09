class university{
    String name = "amu";
    int ranking = 10;

}
class faculty extends university{
    String name= "faculty of science";
    void details() {
        System.out.println(name);
    }
}
class department extends faculty{
    String name = "department of science";
    String chairman=" dr.asim zafar";
    void details(){
        System.out.println("department : "+name);
        System.out.println("chairman: "+ chairman);

    }

    void display(){
        super.details();
        this.details();
    }


}
public class q6 {
    public static void main(String[] args) {
        university u = new department();
        System.out.println(u.ranking);
        ((department) u).display();
    }
}
