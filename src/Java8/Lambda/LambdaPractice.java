package Java8.Lambda;

public class LambdaPractice {
    public static void main(String[] args) {

        //Task 1: Create a Lambda Expression that prints:
        Runnable r =  () ->
                System.out.println("Welcome to Java 8");
        r.run();

        //Task 2: Create a Lambda Expression that accepts a String and prints its length.

        StringLength stringLength = name ->
                System.out.println("String length: " + name.length());
        stringLength.printLength("Abhishek");

        //Task 3: Create a Lambda Expression that accepts two integers and returns their multiplication.
        CalculateMultiplication calculateMultiplication  = (a, b) ->
                (a * b);
        System.out.println("Solution: " + calculateMultiplication.multiplication(10, 20));

    }
}

interface StringLength{
    void printLength(String name);
}

interface CalculateMultiplication{
    int multiplication(int a, int b);
}
