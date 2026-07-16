public class Teacher extends Person{
    private double sal;
    Teacher(String id, String fname, String lname , double sal) {
        super(id, fname, lname);
        setSal(sal);
    }

    public double getSal() {
        return sal;
    }
    public void setSal(double sal) {
        this.sal = sal;
    }

    @Override
    public void report(){
        super.report();
        System.out.println(getSal());
    }
}
