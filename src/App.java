import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class App {
    public static void main(String[] args) {
//        MyList<Person> personMyList = new MyList<>();
//
//        Person person = new Person("Иванов Иван", 1);
//        Person person1 = new Person("Ивовно иван1", 4);
//        Person person2 = new Person("Ивовно иван2", 46);
//
//
//        personMyList.add(person1);
//        personMyList.add(person);
//        personMyList.add(person2);
//
//
//        for (Person next : personMyList) {
//            System.out.println(next);
//        }

        LinkedList<Person> people = new LinkedList<>();

        Person p1 = new Person("Иванов Иван", 71);
        Person pEnd = new Person("Иванов Иван", 15);

        people.add(new Person("Иванов Иван", 1));
        people.add(p1);
        people.add(new Person("Иванов Иван", 81));
        people.add(new Person("Иванов Иван", 18));
        people.add(pEnd);

        for (Object person : people) {
            System.out.println(person);
        }

        System.out.println();
        people.remove(p1);

        for (Object person : people) {
            System.out.println(person);
        }
        System.out.println();
        people.addFirst(new Person("Степан по жизни первый", 111));
        people.remove(pEnd);

        for (Object person : people) {
            System.out.println(person);
        }

    }
}
