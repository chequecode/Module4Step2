package main.topic2.task4_CountEvenNumbers;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CountEvenNumbersDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);
        list.add(30);
        list.add(35);

        long evenCount = list.stream()
                .filter(number -> number%2==0)
                .count();

        System.out.println(evenCount);
    }
}
