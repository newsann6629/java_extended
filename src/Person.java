public class Person {
    private  String id;
    private String fname;
    private String lname;

    Person(String id,String fname,String lname){
        setId(id);
        setFname(fname);
        setLname(lname);
    }

    public void setId(String id) {
        this.id = id;
    }
    public void setFname(String fname) {
        this.fname = fname;
    }
    public void setLname(String lname) {
        this.lname = lname;
    }


    public String getId() {
        return id;
    }
    public String getFname() {
        return fname;
    }
    public String getLname() {
        return lname;
    }

    public void report(){
        System.out.print(this.getId() + " " + this.getFname() + "\t" + this.getLname() + "\t");
    }

}
