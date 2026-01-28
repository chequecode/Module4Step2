package main.topic2.task2_MapToSquare;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SquareNumbersDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        List<Integer> resultList = list.stream()
                .map(number -> number*number)
                .toList();

        resultList.forEach(System.out::println);
    }
}
