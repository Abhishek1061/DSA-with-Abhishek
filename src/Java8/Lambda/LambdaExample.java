package Java8.Lambda;

public class LambdaExample {
    public static void main(String[] args) {

        //Example 1: No parameter
        Runnable r =  () ->
                System.out.println("Hello Java 8");

        r.run();

        //Example 2: One parameter
        Greeting greeting =  name ->
                System.out.println("Hello " + name);
        greeting.sayHello("Abhishek");

        //Example 3: Two Parameters
        Calculator calculator = (a, b) -> a+b;

        System.out.println(
                "Addition: " + calculator.add(10,20)
        );
    }
}

interface Greeting{
    void sayHello(String name);
}

interface Calculator{
    int add(int a, int b);
}
