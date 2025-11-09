class shape{
    int area(int a){
        return a*a;
    }
    int area(int l,int b){
        return l*b;
    }
    double area(double r){
        return 3.14 *r *r;
    }

}
public class q8 {
    public static void main(String[] args) {
        shape s= new shape();
        System.out.println(s.area(5));
        System.out.println(s.area(3.2));
        System.out.println(s.area(5,4));
    }
}
