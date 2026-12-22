package com.example;

import java.util.Arrays;

@FunctionalInterface
interface Function<T> {
    T apply(T o);
}

public class Main {
    public static void main(String[] args) {
        var words = new String[]{"java", "collections", "mapping"};
        var upperWords = arrayMapping(words, String::toUpperCase);
        System.out.println(Arrays.toString(upperWords));

        var numbers = new Integer[]{1, 2, 3, 4, 5};
        var squaredNumbers = arrayMapping(numbers, n -> n * n);
        System.out.println(Arrays.toString(squaredNumbers));
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] arrayMapping(T[] array, Function<T> function) {
        if (array == null)
            throw new IllegalArgumentException("Array must not be null");
        if (function == null)
            throw new IllegalArgumentException("Function must not be null");

        var result = Arrays.copyOf(array, 0);
        result = Arrays.copyOf(result, array.length);

        for (var i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }

        return result;
    }
}