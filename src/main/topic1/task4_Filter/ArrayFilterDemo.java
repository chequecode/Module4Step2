package main.topic1.task4_Filter;

import java.util.ArrayList;
import java.util.List;

public class ArrayFilterDemo {
    public static void main(String[] args) {
        Integer[] array = {5, 12, 7, 20, 3};
        MyPredicate<Integer> biggerThenTen = (n) -> n > 10;
        System.out.println(filterArray(array, biggerThenTen));
    }

    static <T> List<T> filterArray(T[] array, MyPredicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T element : array) {
            if (predicate.test(element)) result.add(element);
        }
        return result;
    }
}
