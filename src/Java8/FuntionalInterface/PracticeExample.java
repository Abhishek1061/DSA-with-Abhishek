package Java8.FuntionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PracticeExample {

    public static void main(String[] args) {

        // Predicate Example
        Predicate<Integer> number =  n -> n%2==0;
        System.out.println(number.test(10));
        System.out.println(number.test(15));

        //Function Example
        Function<String,String> string = name -> name.toUpperCase(Locale.ROOT);
        System.out.println(string.apply("Abhishek"));

        //Consumer Example
        Consumer<String> message = name ->
                System.out.println("Welcome " + name + ", to java 8!");
        message.accept("Abhishek");

        //Supplier Example
        Supplier<String> msg = () ->
              "Learning Java 8";
        System.out.println(msg.get());

        List<String> names =
                Arrays.asList("Abhishek", "Rahul", "Amit", "Ankit");

        Predicate<String> checkLength =
                name -> name.length() > 4;

        Function<String, String> convertToUppercase =
                name -> name.toUpperCase();

        Consumer<String> printName =
                name -> System.out.println(name);

        names.stream()
                .filter(checkLength)
                .map(convertToUppercase)
                .forEach(printName);

    }


}
