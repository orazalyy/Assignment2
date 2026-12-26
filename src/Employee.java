public class Employee extends Person{
    private String position;
    private double salary;
    public Employee(){}
    public Employee(String _name, String _surname, String _pos, double _sal){
        super(_name, _surname);
        setPosition(_pos);
        setSalary(_sal);
    }

    public double getSalary(){return salary;}
    public void setPosition(String _pos){
        position = _pos;
    }
    public void setSalary(double _salary) {
        if (_salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        salary = _salary;
    }

    @Override
    public String toString() {
        return "Employee: " + super.toString();
    }
    public double getPaymentAmount(){
        return salary;
    }
    public String getPosition(){ return position; }
}
