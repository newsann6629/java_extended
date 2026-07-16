public class test {
    public static void main(String[] args){
        Student st = new Student("1001","Teerapat","Intharat",1000);
        new Report(st);
//        st.report();
        Teacher tc = new Teacher("1002","Wuttiwong","Eadsrichai",1000);
        new Report(tc);
    }
}
