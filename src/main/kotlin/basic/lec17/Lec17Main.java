package com.doublej.basic.lec17;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Lec17Main {

    public static void main(String[] args) {

        List<Fruit> fruits = Arrays.asList(
          new Fruit("apple", 1_000),
          new Fruit("apple", 1_200),
          new Fruit("apple", 2_100),
          new Fruit("banana", 3_400),
          new Fruit("banana", 8_900)
        );

        List<Fruit> reuslts = filterFruits(fruits, (item) -> item.getName().equals("apple") && item.getPrice() < 2000);

        reuslts.forEach(System.out::println);

    }

    public static List<Fruit> filterFruits(List<Fruit> fruits, Predicate<Fruit> fruitFilter) {
        List<Fruit> results = new ArrayList<>();

        for (Fruit fruit : fruits) {
            if (fruitFilter.test(fruit)) {
                results.add(fruit);
            }
        }

        return results;
    }


    public static class Fruit {
        private String name;
        private int price;

        public Fruit(String name, int price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public int getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "Fruit{" +
                    "name='" + name + '\'' +
                    ", price=" + price +
                    '}';
        }
    }
}
