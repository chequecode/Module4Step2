package main.topic1.task2_StringModifier;

public class StringModifierDemo {
    public static void main(String[] args) {
        StringModifier upToCase = (String str) -> str.toUpperCase() + "!";
        System.out.println(upToCase.modify("small word"));
    }
}
