public class Student extends Person {
    private double gpa;
    Student(String id, String fname, String lname , double gpa) {
        super(id, fname, lname);
        setGpa(gpa);
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public void report(){
        super.report();
        System.out.println(getGpa());
    }
}
