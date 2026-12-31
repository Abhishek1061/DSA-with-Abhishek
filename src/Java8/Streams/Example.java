package Java8.Streams;

import java.util.Arrays;
import java.util.List;

public class Example {

    public static void main(String[] args) {

        List<Integer> numbers =  Arrays.asList(10,15,20,25,30,35,40);

        //Traditional for loop
//        for(int number: numbers){
//            if(number > 25){
//                System.out.println(number);
//            }
//        }

        // Streams
        numbers.stream()
                .filter(n -> n > 25)
                .forEach(System.out::println);
    }
}
