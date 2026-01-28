package main.topic2.task7_JoinStrings;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStringsDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("elephant");
        list.add("cat");
        list.add("hippopatamus");
        list.add("dog");

        String unitedList = list.stream()
                .collect(Collectors.joining());

        System.out.println(unitedList);
    }
}
