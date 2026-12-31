package Java8.Lambda;

public class Example {

    public static void main(String[] args) {

        // Traditional method
        Runnable runnable =  new Runnable(){
            public void run(){
                System.out.println("Thread is running");
            }
        };

        // Java 8 lambda
        Runnable runnable1 = () -> {
            System.out.println("Thread is running");
        };

        Thread thread =  new Thread(runnable1);
        thread.start();

        // more simplified version of lambda

        Thread thread1 =  new Thread(
                () -> System.out.println("Thread is running")
        );

        thread1.start();


        //Lambda Expression Syntax
        //(parameters) -> { expression or statements }
    }
}
