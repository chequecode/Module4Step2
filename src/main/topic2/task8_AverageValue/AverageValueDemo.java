package main.topic2.task8_AverageValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

public class AverageValueDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        OptionalDouble averageValue = list.stream()
                .mapToInt(Integer::intValue)
                .average();

        averageValue.ifPresent(System.out::println);
    }
}
