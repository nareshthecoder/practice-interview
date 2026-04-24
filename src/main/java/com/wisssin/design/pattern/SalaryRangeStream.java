package com.wisssin.design.pattern;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class SalaryRangeStream {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("John", 20000),
                new Employee("Alice", 30000),
                new Employee("Bob", 60000),
                new Employee("David", 50000)
        );

        Map<String, List<Employee>> grouped =
                employees.stream()
                        .collect(Collectors.groupingBy(emp -> {
                            if (emp.salary <= 25000) return "Low range";
                            else if (emp.salary <= 50000) return "Mid range";
                            else return "High range";
                        }));

        grouped.forEach((range, emps) -> {
            System.out.println(range + ":");
            emps.forEach(e -> System.out.println("  " + e.name));
        });
    }
}