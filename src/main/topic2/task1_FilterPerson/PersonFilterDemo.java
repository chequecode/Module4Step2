package main.topic2.task1_FilterPerson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PersonFilterDemo {
    public static void main(String[] args) {
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("roman", 21));
        personList.add(new Person("vovan", 31));
        personList.add(new Person("gildin", 32));

        List<Person> editedList = personList.stream()
                .filter(person -> person.getAge()>30)
                .toList();

        for (Person person : editedList) {
            System.out.println(person.toString());
        }
    }
}
