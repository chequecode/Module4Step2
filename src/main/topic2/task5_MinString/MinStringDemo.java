package main.topic2.task5_MinString;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MinStringDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("elephant");
        list.add("cat");
        list.add("hippopatamus");
        list.add("dog");
        list.add("lion");
        list.add("go");

//        Optional<String> minString = list.stream()
//                .min(Comparator.comparingInt(String::length));

        list.stream()
                .min(Comparator.comparingInt(String::length))
                .ifPresent(System.out::println);
    }
}
