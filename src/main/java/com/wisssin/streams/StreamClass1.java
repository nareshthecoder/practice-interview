package com.wisssin.streams;

import java.util.List;

public class StreamClass1 {
    public static void main(String[] args) {

        List<Person> list2 = List.of(
                new Person("mad", 20),
                new Person("jon", 15),
                new Person("don", 25)
        );

        int totalAge = list2.stream().mapToInt(Person::age).sum();
        double threshold = totalAge * 0.30;

        List<Person> aboveThirtyPercent = list2.stream()
                .filter(person -> person.age() > threshold)
                .toList();

        System.out.printf("Total age: %d%n", totalAge);
        System.out.printf("Age threshold (30%% of total): %.2f%n", threshold);
        System.out.println("People with age > 30% of total:");
        aboveThirtyPercent.forEach(person ->
                System.out.printf("%s (%d)%n", person.name(), person.age()));
    }

    private record Person(String name, int age) {
    }
}
