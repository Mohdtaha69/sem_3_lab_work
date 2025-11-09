class Employee {

    String empname;
    int empid;

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    class salary {

        int basic;
        int hra;
        int pf;

        void displaysalary() {
            System.out.println(basic + hra + pf);
        }

        public int getBasic() {
            return basic;
        }

        public void setBasic(int basic) {
            this.basic = basic;
        }

        public int getHra() {
            return hra;
        }

        public void setHra(int hra) {
            this.hra = hra;
        }

        public int getPf() {
            return pf;
        }

        public void setPf(int pf) {
            this.pf = pf;
        }

    }

    class joiningdate {

        int day;
        String month;
        int year;

        public int getDay() {
            return day;
        }

        public void setDay(int day) {
            this.day = day;
        }

        public String getMonth() {
            return month;
        }

        public void setMonth(String month) {
            this.month = month;
        }

        public int getYear() {
            return year;
        }

        public void setYear(int year) {
            this.year = year;
        }

        void displaysate() {
            System.out.println(day + " " + month + " " + year);
        }
    }

    void empployedeatails(salary s, joiningdate jd) {
        System.out.println("employee name: " + empname);
        System.out.println("employee id: " + empid);

        s.displaysalary();
        jd.displaysate();
    }

}

public class q7 {

    public static void main(String[] args) {
        Employee E = new Employee();
        E.setEmpid(123);
        E.setEmpname("taha");
        Employee.salary s = E.new salary();
        s.setBasic(200000);
        s.setHra(2000);
        s.setPf(80000);
        Employee.joiningdate jd = E.new joiningdate();
        jd.setDay(10);
        jd.setYear(2006);
        jd.setMonth("july");
        E.empployedeatails(s, jd);
    }
}
