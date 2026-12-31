
package Java8.MethodReferences;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class MethodReferencePractice {

    // Task 1: Static method
    public static void printMessage(String message) {
        System.out.println(message);
    }

    // Task 2: Instance method of a particular object
    public void display(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {

        // 1. Static Method Reference
        Consumer<String> staticReference =
                MethodReferencePractice::printMessage;

        staticReference.accept("Learning Java 8 Method References");


        // 2. Instance Method Reference of a Particular Object
        MethodReferencePractice obj = new MethodReferencePractice();

        Consumer<String> instanceReference = obj::display;

        instanceReference.accept("Abhishek");


        // 3. Instance Method Reference of an Arbitrary Object
        List<String> names = Arrays.asList("abhishek", "rahul", "amit");

        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);


        // 4. Constructor Reference
        Supplier<Employee> employeeSupplier = Employee::new;

        Employee employee = employeeSupplier.get();
    }
}

// Employee class for constructor reference
class Employee {

    public Employee() {
        System.out.println("Employee object created successfully");
    }
}
