import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
public class Main {

    public static void printData(Iterable<Person> people) {
        for (Person cur : people) {
            System.out.printf("%s earns %.2f tenge%n", cur, cur.getPaymentAmount());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Person> arr = new ArrayList<>();
        arr.add(new Employee("John", "Lennon", "Singer", 27045.78));
        //System.out.println(arr.get(0));
        arr.add(new Employee("Jackson", "Michael", "Singer", 94054.55));
        arr.add(new Student("Orazaly", "Shatyrkhan", 3.12));
        arr.add(new Student("Diego", "LowMindovich", 1.8));
        arr.add(new Employee("Leo", "Messi", "Footballer", 999999999.07));
        //arr.add(new Employee("Kylian", "Mbappe", "MafiaBoss", -1877.7));

        Collections.sort(arr);
        printData(arr);
    }
}