package main.topic2.task6_UniqueValues;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UniqueValuesDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        list.add(4);
        list.add(5);
        list.add(1);

        List<Integer> sortedList = list.stream().distinct().toList();
        System.out.println(sortedList);
    }
}
