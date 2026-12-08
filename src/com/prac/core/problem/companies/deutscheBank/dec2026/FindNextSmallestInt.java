package com.prac.core.problem.companies.deutscheBank.dec2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FindNextSmallestInt {

    public static void main(String[] args) {

        int size = new Random().nextInt(1, 15);
        System.out.println("List Size: " + size);
        Supplier<Integer> getInteger = () -> new Random().nextInt(100);

        System.out.print("List :: ");
        int iVal = Stream.iterate(1, n -> n + 1)
                .limit(size)
                .map(m -> getInteger.get().intValue())
                .collect(Collectors.toList())
                .stream()
                .peek(p -> System.out.print(p + " "))
                .filter(f -> f > 0)
//                .sorted()
                .max(Integer::compareTo)
                .orElse(0);

        System.out.println("\nNext Smallest :: " + (iVal + 1));

        int[] nums = {0, 1, 3, 2, 4};
        System.out.println("\nGiven Array :: "+Arrays.toString(nums));
        int x = IntStream.iterate(1, n -> n + 1)
                .filter(n -> Arrays.stream(nums).noneMatch(y -> y == n))
                .findFirst().orElse(0);
        System.out.println("Next Positive Integer " + x);

        System.out.println("\n********** Java 7 Code *************");
        System.out.println("Given Array :: "+Arrays.toString(nums));
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (num > 0) {
                set.add(num);
            }
        }

        int smallest = 1;
        System.out.println("Set :: " + set);

        while (set.contains(smallest)) {
            smallest++;
        }

        System.out.println("Next smallest: " + smallest);

        System.out.print("\nNew Randoms : ");
        int max = new Random().ints()
                .distinct()
                .limit(5)
                .boxed()
                .sorted()
                .distinct()
                .filter(f -> f > 0)
                .peek(e -> System.out.print(e + " "))
                .max(Integer::compareTo)
                .get();
        System.out.println("\nNext Max Item: " + (max + 1));
    }
}

//find next smallest positive integer