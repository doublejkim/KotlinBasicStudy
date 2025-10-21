package com.doublej.basic.lec15;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lec15CollectionsMain {

    public static void main(String[] args) {

        final List<Integer> numbers = Arrays.asList(10, 20);

        numbers.forEach(System.out::println);


        // ~ jdk 8
        Map<Integer, String> oldMap = new HashMap<>();
        oldMap.put(1, "AAA");
        oldMap.put(2, "BBB");

        // jdk 9 ~
        Map<Integer, String> newMap = Map.of(3, "CCC", 4, "DDD");
    }
}
