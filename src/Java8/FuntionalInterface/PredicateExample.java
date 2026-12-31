package Java8.FuntionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateExample {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 15, 20, 25, 30, 35);

        Predicate<Integer> checkNumber = n -> n > 20;

        numbers.stream()
                .filter(checkNumber)
                .forEach(System.out::println);
    }
}