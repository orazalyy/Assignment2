public class Student extends Person {
    private double gpa;
    public Student(){}
    public Student(String _name, String _surname, double _gpa){
        super(_name, _surname);
        gpa = _gpa;
    }

    public double getGpa() {return gpa;}
    public void setGpa(double _gpa) {gpa = _gpa;}

    @Override
    public String toString(){
        return "Student: " + super.toString();
    }
    public double getPaymentAmount(){
        double stipend = 0.0;
        if(gpa > 2.67){
            stipend = 36660.00;
        }
        return stipend;
    }
    public String getPosition() {
        return "Student";
    }
}

