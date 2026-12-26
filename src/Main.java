import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    public static void printData(Iterable<Person> people) {
        for (Person cur : people) {
            System.out.printf("%s earns %.2f tenge%n", cur, cur.getPaymentAmount());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
/*
        Person[] persons = new Person[2];
        for(int i = 0; i < persons.length; i++){
            String name = sc.next();
            String surname = sc.next();

            persons[i] = new Person(name, surname);
        }
        for(int i = 0; i < persons.length; i++){
            System.out.println("Name : " + persons[i].getName() + " " + persons[i].getSurname() + ".");
        }
*/
        ArrayList<Person> arr = new ArrayList<>();
        /*for(int i = 0; i < 2; i++){
            String name = sc.next();
            String surname = sc.next();
            Person _person = new Person(name, surname);
            arr.add(_person);
            System.out.println(arr.get(i));
        }*/
        arr.add(new Employee("John", "Lennon", "Singer", 27045.78));
        //System.out.println(arr.get(0));

        printData(arr);
    }
}