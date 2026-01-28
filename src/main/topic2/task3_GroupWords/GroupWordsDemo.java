package main.topic2.task3_GroupWords;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupWordsDemo {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>();
        stringList.add("apple");
        stringList.add("ant");
        stringList.add("banana");
        stringList.add("berry");
        stringList.add("cherry");
        stringList.add("carrot");

        Map<Character, List<String>> sortedMap = stringList.stream()
                .collect(Collectors.groupingBy(word -> word.charAt(0)));

        sortedMap.forEach((letter, wordList) ->
                System.out.println(letter + " " + wordList));
    }
}
