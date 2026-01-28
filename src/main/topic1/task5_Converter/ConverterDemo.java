package main.topic1.task5_Converter;

import java.util.Arrays;

public class ConverterDemo {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        Converter converter = x -> x*x;
        System.out.println(Arrays.toString(converterArray(array, converter)));
    }

    static int[] converterArray(int[] array, Converter converter) {
        int[] convertedArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            convertedArray[i] = converter.convert(array[i]);
        }
        return convertedArray;
    }
}
