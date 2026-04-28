package org.example;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static int removeDuplicates(int[] nums) {
        int count=1;
        for (int i=1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[count++] = nums[i];
            }
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        return count;
    }

    public static void main(String[] args) {
        // 1. Write a Java program to calculate the average of a list of integers using streams.
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Integer[] listInt = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // OptionalDouble average = Arrays.stream(listInt).average();
        // average.ifPresent(System.out::println);
        Double average = Arrays.stream(listInt).mapToDouble(Integer::doubleValue).average().orElse(0.0);
        System.out.println(average);

        // 2. Write a Java program to convert a list of strings to uppercase or lowercase using streams.
        List<String> uppercaseList, lowercaseList;
        List<String> radomList = Arrays.asList("Car", "Ball", "Crocodile", "Data", "Elephant", "Furniture");
        uppercaseList = radomList.stream().map(String::toUpperCase).toList();
        lowercaseList = radomList.stream().map(String::toLowerCase).toList();

        System.out.println(uppercaseList);
        System.out.println(lowercaseList);

        // 3. Write a Java program to calculate the sum of all even, odd numbers in a list using streams.
        List<Integer> oddNumbers, evenNumbers;
        List<Integer> listNumbers = Arrays.asList(1, 7, 8, 10, 11, 22, 44, 66, 4, 1, 2);
        oddNumbers = listNumbers.stream().filter(n -> n % 2 != 0).toList();
        int sumOdd = oddNumbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Odd numbers: " + oddNumbers);
        System.out.println("Sum odd: " + sumOdd);

        evenNumbers = listNumbers.stream().filter(n -> n % 2 == 0).toList();
        int sumEven = evenNumbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Sum even: " + sumEven);

        // 4. Write a Java program to remove all duplicate elements from a list using streams.
        List<Integer> listWithoutDuplicates;
        List<Integer> listWithDuplicates = Arrays.asList(1, 2, 1, 3, 4, 5, 5, 6, 1, 7, 10, 12, 10, 11, 31);
        listWithoutDuplicates = listWithDuplicates.stream().distinct().toList();

        System.out.println("List withouth duplicates: " + listWithoutDuplicates);


        // 5. Write a Java program to count the number of strings in a list that start with a specific letter using streams.
        List<String> filteredStrings;
        List<String> stringsWithStart = Arrays.asList("Abacatada", "Acerola", "Kwi", "Morango", "Coco", "Marmelo", "Manga", "Sapoti", "Siriguela");

        char query = 'm';
        filteredStrings = stringsWithStart.stream()
                .filter(word -> word.toLowerCase().startsWith(String.valueOf(query)))
                .toList();
        long numberOfOccurrencies = stringsWithStart.stream()
                .filter(word -> word.toLowerCase().startsWith(String.valueOf(query)))
                .count();

        System.out.println("Result of strings that start with " + query + ": " + filteredStrings);
        System.out.println("Number of strings that start with " + query + ": " + numberOfOccurrencies);
        // 6. Write a Java program to sort a list of strings in alphabetical order, ascending and descending using streams.

        int[] nums = {1,1,2,3,4};
        int size = removeDuplicates(nums);

        System.out.println("Size without duplicates: " + size);

        // 7. Write a Java program to find the maximum and minimum values in a list of integers using streams.


        // 8. Write a Java program to find the second smallest and largest elements in a list of integers using streams.


    }

}