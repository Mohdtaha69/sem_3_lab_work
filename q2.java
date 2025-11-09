public class Q2 {
   interface Account{
        void deposit();
        void withdraw();
        static void aboutbank(){
            System.out.println("Private Bank...");
        }    
        default void takeloan(){
            System.out.println("loan application pending...");
        }
    }
    class Saving implements Account{
        public void deposit(){
            System.out.println("Amount deposited in saving account...");
        }
        public void withdraw(){
            System.out.println("Amount withdrawal successfully from saving account.");
        }
        public void takeloan(){
            System.out.println("Loan granted...");
        }
    }
    class Current implements Account{
       public void deposit(){
            System.out.println("Amount deposited in current account...");
        }
        public void withdraw(){
            System.out.println("Amount withdrawal successfully from current account.");
        }
    }
    public static void main(String[] args) {
        Q2 obj = new Q2();
        Account.aboutbank();
        Saving s = obj.new Saving();
        s.deposit();
        s.withdraw();
        s.takeloan();
        Current c = obj.new Current ();
        c.deposit();
        c.withdraw();
        c.takeloan();
    }    
}
