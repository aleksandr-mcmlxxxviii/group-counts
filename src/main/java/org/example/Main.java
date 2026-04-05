package org.example;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Integer[] test1 = {1, 2, 3, 4, 5, 1, 3, 5, 1};
        Double[] test2 = {0.1, 0.01, 0.1, 5.5, 5.0, 5.5, 5.5, 5.0};
        String[] test3 = {"ab", "bc", "cd", "ab", "cd"};

        System.out.println(countOfElements(test1));
        System.out.println(countOfElements(test2));
        System.out.println(countOfElements(test3));
    }

    private static <T> Map<T, Integer> countOfElements (T[] array){
        if (array == null){
            return new HashMap<>();
        }

        Map<T, Integer> map = new HashMap<>();

        for (T el : array) {
            map.put(el, map.getOrDefault(el, 0) + 1);
        }

        return map;
    }
}
