public abstract class Person implements Payable, Comparable<Person> {
    private static int idGen = 1;
    private int id;
    private String name;
    private String surname;

    //Constructors;

    public Person(){
        this.id = idGen++;
    }

    public Person(String _name, String _surname){
        this();
        name = _name;
        surname = _surname;
    }



    //getters;
    public String getName(){return name;}
    public int getID(){return id;}
    public String getSurname(){return surname;}

    //setters;
    public void setName(String _name){
        name = _name;
    }
    public void setSurname(String _surname){
        surname = _surname;
    }

    public abstract String getPosition();

    @Override
    public String toString(){
        return (id + ". " + name + " " + surname);
    }
    public int compareTo(Person other){
        return Double.compare(getPaymentAmount(), other.getPaymentAmount());
    }
}
