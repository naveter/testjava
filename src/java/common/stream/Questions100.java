package common.stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 100 Java Streams Interview Questions with Solutions and Outputs
 * https://medium.com/@bhangalekunal2631996/100-java-streams-interview-questions-with-solutions-and-outputs-2afb0713ceec
 */

public class Questions100 {

    public static void go() {
        Questions100 q100 = new Questions100();
//        q100.run1_10();
//        q100.run11_27();
//        q100.run28_40();
//        q100.run41_50();
//        q100.run51_60();
//        q100.run51_90();
        q100.groupPart();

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

    private void run28_40() {

        // 28. Group a List of Objects by a Specific Attribute
        class Person {
            String name;
            int age;
            Person(String name, int age) {
                this.name = name;
                this.age = age;
            }
            public int getAge() {
                return age;
            }
        }

        List<Person> people = List.of(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 25)
        );

        Map<Integer, List<Person>> groupedByAge = people.stream()
                .collect(Collectors.groupingBy(Person::getAge));
        System.out.println("Grouped by Age: " + groupedByAge);

        // 29. Partition a List of Integers into Even and Odd Numbers
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Partitioned: " + partitioned);

        // 30. Merge Two Lists into a Single List
        List<Integer> list1 = List.of(1, 2, 3);
        List<Integer> list2 = List.of(4, 5, 6);
        List<Integer> merged = Stream.concat(list1.stream(), list2.stream())
                .collect(Collectors.toList());
        System.out.println("Merged List: " + merged);

        // 31. Find the Intersection of Two Lists
        List<Integer> intersection = list1.stream()
                .filter(list2::contains)
                .collect(Collectors.toList());
        System.out.println("Intersection: " + intersection);

        // 33. Find the Difference Between Two Lists
        List<Integer> difference = list1.stream()
                .filter(n -> !list2.contains(n))
                .collect(Collectors.toList());
        System.out.println("Difference: " + difference);

        // 34. Count the Occurrences of Each Element in a List
        List<String> words = List.of("apple", "banana", "apple", "orange");
        Map<String, Long> wordCounts = words.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println("Word Counts: " + wordCounts);

        // 35. Count the Occurrences of Each Character in a String
        String input = "hello";
        Map<Character, Long> charCounts = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println("Character Counts: " + charCounts);

        // 36. Count the Occurrences of Each Word in a String
        String input2 = "hello world hello";
        Map<String, Long> wordCounts2 = Arrays.stream(input2.split(" "))
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println("Word Counts: " + wordCounts2);

        // 37. Count the Occurrences of Each Vowel in a String
        Map<Character, Long> vowelCounts = input.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> "aeiou".contains(String.valueOf(c)))
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println("Vowel Counts: " + vowelCounts);

        // 38. Count the Occurrences of Each Digit in a String
        String input3 = "hello 123 world 456";
        Map<Character, Long> digitCounts = input3.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isDigit)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println("Digit Counts: " + digitCounts);

        // 39. Reverse a List Using Streams
        List<Integer> numbers1 = List.of(1, 2, 3, 4, 5);
        List<Integer> reversed = numbers1.stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    Collections.reverse(list);
                    return list;
                }));
        System.out.println("Reversed List: " + reversed);

        // 40. Reverse a String Using Streams
        String input4 = "hello";
        String reversed2 = input4.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .reduce("", (a, b) -> b + a);
        System.out.println("Reversed String: " + reversed2);

    }

    private void run41_50() {
        // 41. Find the Most Frequent Element in a List
        List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        String mostFrequent = words.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
        System.out.println("Most Frequent: " + mostFrequent);

        // 43. Find the First Non-Repeated Character in a String
        String input = "hello";
        Character firstNonRepeated = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println("First Non-Repeated Character: " + firstNonRepeated);

        // 45. Check if a String is a Palindrome
        String input2 = "madam";
        boolean isPalindrome = IntStream.range(0, input2.length() / 2)
                .allMatch(i -> input2.charAt(i) == input2.charAt(input2.length() - 1 - i));
        System.out.println("Is Palindrome: " + isPalindrome);

        // 46. Find All Anagrams of a String from a List
        List<String> words2 = List.of("listen", "silent", "enlist", "google", "inlets");
        String target = "silent";
        List<String> anagrams = words2.stream()
                .filter(word -> Arrays.equals(
                        word.chars().sorted().toArray(),
                        target.chars().sorted().toArray()
                ))
                .collect(Collectors.toList());
        System.out.println("Anagrams: " + anagrams);

        // 47. Generate the Fibonacci Sequence Using Streams
        Stream.iterate(new int[]{0, 1}, fib -> new int[]{fib[1], fib[0] + fib[1]})
                .limit(10)
                .map(fib -> fib[0])
                .forEach(System.out::println);

        // 48. Generate a List of Random Numbers Using Streams
        List<Integer> randomNumbers = Stream.generate(() -> new Random().nextInt(100))
                .limit(10)
                .collect(Collectors.toList());
        System.out.println("Random Numbers: " + randomNumbers);

        // 49. Flatten a List of Lists into a Single List
        List<List<Integer>> listOfLists = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9)
        );
        List<Integer> flattened = listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("Flattened List: " + flattened);

        // 50. Find the Sum of All Even Numbers in a Nested List
        List<List<Integer>> listOfLists2 = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9)
        );
        int sum = listOfLists2.stream()
                .flatMap(List::stream)
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum of Even Numbers: " + sum);

    }

    private void run51_90() {
        // 52. Find the Longest Palindrome in a List of Strings
        List<String> words = List.of("madam", "racecar", "apple", "banana", "level");
        String longestPalindrome = words.stream()
                .filter(word -> word.equals(new StringBuilder(word).reverse().toString()))
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println("Longest Palindrome: " + longestPalindrome);

        // 54. Find the Longest Word in a String
        String input = "hello world this is a test";
        String longestWord = Arrays.stream(input.split(" "))
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println("Longest Word: " + longestWord);

//        Path path = Paths.get("sample.txt");
//        long uniqueWordCount = Files.lines(path)

        // 62. Filter and Transform Data Fetched from a Database
//        List<Employee> employees = // Fetch from database
//        Map<String, List<String>> namesByDept = employees.stream()
//                .filter(e -> e.getSalary() > 50000)
//                .collect(Collectors.groupingBy(
//                        Employee::getDepartment,
//                        Collectors.mapping(Employee::getName, Collectors.toList())
//                ));
//        System.out.println("Names by Department: " + namesByDept);

        // 71. Remove All Vowels from a String
        String input2 = "hello world";
        String result = input2.chars()
                .filter(c -> !"aeiou".contains(String.valueOf((char) c)))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println("Result: " + result);

        // 74. Remove All Special Characters from a String
        String input3 = "hello@world!";
        String result2 = input3.chars()
                .filter(c -> Character.isLetterOrDigit(c) || Character.isWhitespace(c))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println("Result: " + result2);

        // 75. Extract All Digits from a String and Sum Them
        String input4 = "hello 123 world 456";
        int sum = input4.chars()
                .filter(Character::isDigit)
                .map(Character::getNumericValue)
                .sum();
        System.out.println("Sum of Digits: " + sum);

        // 90. Find the Sum of All Elements Greater Than a Specific Value
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int threshold = 5;
        int sum2 = numbers.stream()
                .filter(n -> n > threshold)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum of Elements > " + threshold + ": " + sum2);

    }

    private void groupPart() {
        Stream<Phone> phoneStream = Stream.of(new Phone("iPhone X", "Apple", 600),
                new Phone("Pixel 2", "Google", 500),
                new Phone("iPhone 8", "Apple",450),
                new Phone("Galaxy S9", "Samsung", 440),
                new Phone("Galaxy S8", "Samsung", 340));

        // совокупная цена всех ее смартфонов
        Map<String, Integer> phonesByCompany = phoneStream.collect(
                Collectors.groupingBy(Phone::getCompany, Collectors.summingInt(Phone::getPrice)));
        for(Map.Entry<String, Integer> item : phonesByCompany.entrySet()){
            System.out.println(item.getKey() + " - " + item.getValue());
        }

        // найдем для каждой компании телефон с минимальной ценой
        Map<String, Optional<Phone>> phonesByCompany2 = phoneStream.collect(
                Collectors.groupingBy(Phone::getCompany,
                        Collectors.minBy(Comparator.comparing(Phone::getPrice))));
        for(Map.Entry<String, Optional<Phone>> item : phonesByCompany2.entrySet()){
            System.out.println(item.getKey() + " - " + item.getValue().get().getName());
        }

        // summarizing - statistic join


    }

    class Phone{

        private String name;
        private String company;
        private int price;

        public Phone(String name, String comp, int price){
            this.name=name;
            this.company=comp;
            this.price = price;
        }

        public String getName() { return name; }
        public int getPrice() { return price; }
        public String getCompany() { return company; }
    }

}
