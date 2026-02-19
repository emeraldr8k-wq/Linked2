package ru.example.edu;

import java.util.*;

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

        List<Person> people = new ArrayList<>();

        people.add(new Person("Иванов Иван", 1));
        people.add(new Person("Иванов Иван", 15));
        people.add(new Person("Иванов Иван", 71));
        people.add(new Person("Иванов Иван", 81));
        people.add(new Person("Иванов Иван", 18));

        Collections.sort(people);
        System.out.println(people);

    }
}
