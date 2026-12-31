package Java8.FuntionalInterface;

import java.util.function.Consumer;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class ConsumerExample {

    public static void main(String[] args) {

        Employee employee = new Employee("Abhishek", 30000);

        Consumer<Employee> updateSalary =
                emp -> emp.salary = emp.salary + 5000;

        updateSalary.accept(employee);

        System.out.println(employee.salary);
    }
}