package common.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 100 Java Streams Interview Questions with Solutions and Outputs
 * https://medium.com/@bhangalekunal2631996/100-java-streams-interview-questions-with-solutions-and-outputs-2afb0713ceec
 */

public class Questions100 {

    public static void go() {
        Questions100 q100 = new Questions100();
        q100.run1_10();
        q100.run11_27();
        q100.run28_48();

    }

    private void run1_10() {
        // 1. Find the Sum of All Elements in a List
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Integer sum = numbers.stream().reduce(0, (a, b) -> a + b);
        int sum2 = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("1.Sum: " + sum);

        // 3. Find the Average of All Elements in a List
        double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("Average: " + average);

        // 4. Find the Maximum Element in a List
        int max = numbers.stream().max(Integer::compare).orElse(0);
        System.out.println("Max: " + max);

        // 7. Check if a List Contains a Specific Element
        boolean contains = numbers.stream().anyMatch(n -> n == 3);
        System.out.println("Contains 3: " + contains);

        // 8. Filter Out Even (Odd) Numbers from a List
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even Numbers: " + evenNumbers);

        // 10. Convert a List of Strings to Uppercase
        List<String> words = List.of("hello", "world");
        List<String> uppercaseWords = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase Words: " + uppercaseWords);

    }

    private void run11_27() {

        // 13. Find the Last Element in a List
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        int last = numbers.stream().reduce((a, b) -> b).orElse(0);
        System.out.println("Last Element: " + last);

        // 14. Check if All Elements in a List Satisfy a Condition
        boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
        System.out.println("All Even: " + allEven);

        // 20. Sort a List of Strings by Their Length
        List<String> words = List.of("apple", "banana", "kiwi");
        List<String> sortedWords = words.stream()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());
        System.out.println("Sorted Words by Length: " + sortedWords);

        // 21. Find the Sum of Digits of a Number
        int number = 12345;
        int sum = String.valueOf(number).chars()
                .map(Character::getNumericValue)
                .sum();
        System.out.println("Sum of Digits: " + sum);

        // 23. Find the Second-Largest Element in a List
        int secondLargest = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0);
        System.out.println("Second Largest: " + secondLargest);

        // 25. Find the Longest String in a List
        String longest = words.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println("Longest Word: " + longest);

        // 27. Group a List of Strings by Their Length
        Map<Integer, List<String>> groupedByLength = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by Length: " + groupedByLength);

    }

    private void run28_48() {

        // 28. Group a List of Objects by a Specific Attribute
        @Data
        @AllArgsConstructor
        class Person {
            String name;
            int age;
            // Constructor, getters, and setters
        }

        List<Person> people = List.of(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 25)
        );

        Map<Integer, List<Person>> groupedByAge = people.stream()
                .collect(Collectors.groupingBy(Person::getAge));
        System.out.println("Grouped by Age: " + groupedByAge);


    }

}
