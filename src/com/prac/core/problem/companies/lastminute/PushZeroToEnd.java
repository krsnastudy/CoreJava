package com.prac.core.problem.companies.lastminute;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PushZeroToEnd {

    public static void main(String[] args) {

        int[] array1 = {1, 8, 3, 0, 2, 0, 1, 10, 13, 0};
        reorder(array1);
        System.out.println(Arrays.toString(array1));

        int[] array2 = {0, 3, 5, 9, 0, 0, 23, 2};
        reorder(array2);
        System.out.println(Arrays.toString(array2));

        System.out.println();
        int[] array3 = {9, 0, 5, 1, 8, 3, 0, 2, 0, 1, 10, 13, 0};
        reorderNew(array3);

        System.out.println();
        int[] array4 = {7, 0, 4, 1, 6, 3, 0, 9, 5, 0, 14, 11, 10, 0, 12, 0};
        reorder_jdk8(array4);

    }

    public static void reorder(int[] arr) {
        int k = 0;

        for (int i : arr) {
            if (i != 0) {
                arr[k++] = i;
            }
        }

        while (k < arr.length)
            arr[k++] = 0;
    }

    public static void reorderNew(int[] arr) {
        int[] rArr = new int[arr.length];
        int i = 0;
        System.out.println("Given :: " + Arrays.toString(arr));

        Arrays.sort(arr);
        System.out.println("Sort  :: " + Arrays.toString(arr));

        for (int e : arr) {
            if (e > 0) {
                rArr[i] = e;
                i++;
            }
        }
        System.out.println("Moved :: " + Arrays.toString(rArr));
    }

    public static void reorder_jdk8(int[] A) {
        long zeros = Arrays.stream(A).filter(x -> x == 0).count();

        int[] result1 = IntStream.concat(
                Arrays.stream(A).filter(x -> x != 0), // non-zeros, original order
                IntStream.generate(() -> 0).limit(zeros)  // then the zeros
        ).toArray();

        System.out.println("Reordered [IntStream.concat]     :: " + Arrays.toString(result1));

        Map<Boolean, List<Integer>> p = Arrays.stream(A)
                .boxed()
                .collect(Collectors.partitioningBy(x -> x != 0));

        int[] result2 = Stream.concat(p.get(true).stream(), p.get(false).stream())
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println("Reordered [Stream.concat]        :: " + Arrays.toString(result2));

        int[] result3 = Arrays.stream(A)
                .boxed()
                .sorted(Comparator.comparing(x -> x == 0))   // false (non-zero) before true (zero)
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println("Reordered [Comparator.comparing] :: " + Arrays.toString(result3));
    }
}


/*
Input: A[] = {1, 8, 3, 0, 2, 0, 1, 10, 13, 0}
Output: {1, 8, 3, 2, 1, 10, 13, 0, 0, 0}

Input: A[] = {0, 3, 5, 9, 0, 0, 23, 2}
Output: {3, 5, 9, 23, 2, 0, 0, 0}

*/