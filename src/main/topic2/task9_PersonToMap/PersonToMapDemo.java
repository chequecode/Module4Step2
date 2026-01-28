package main.topic2.task9_PersonToMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PersonToMapDemo {
    public static void main(String[] args) {
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("roman", 21));
        personList.add(new Person("vovan", 31));
        personList.add(new Person("gildin", 32));

        Map<String, Integer> mappedList = personList.stream()
                // специально оставил два варианта, чтобы не забыть
                .collect(Collectors.toMap(Person::getName, person -> person.getAge()));

        mappedList.forEach((string, integer) -> System.out.println(string + " " + integer));
    }
}
