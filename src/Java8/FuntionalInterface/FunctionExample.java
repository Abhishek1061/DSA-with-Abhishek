package Java8.FuntionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionExample {

    public static void main(String[] args) {

        List<String> names =
                Arrays.asList("Abhishek", "Rahul", "Amit");

        Function<String, Integer> getLength =
                name -> name.length();

        names.stream()
                .map(getLength)
                .forEach(System.out::println);
    }
}