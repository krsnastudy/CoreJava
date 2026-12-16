package com.prac.core.jdks.jdk5.string;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class SecondSmallestInArray {
    public static void main(String args[]) {
        int arr[] = {12, 13, 17, 10, 34, 1};
        int n = arr.length;
        System.out.println("Given Array :: " + Arrays.toString(arr));

        int smallest = Integer.MAX_VALUE;
        System.out.println("smallest: " + smallest);
        // traversing the array to find smallest element.
        for (int i = 0; i < n; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("smallest element is: " + smallest);

        int second_smallest = Integer.MAX_VALUE;

        // traversing the array to find second smallest element
        for (int i = 0; i < n; i++) {
            if (arr[i] < second_smallest
                    && arr[i] > smallest) {
                second_smallest = arr[i];
            }
        }
        System.out.println("second smallest element is: " + second_smallest);
        System.out.println();
        /** Streams API **/
        System.out.println("Given Array           :: " + Arrays.toString(arr));
        System.out.println("Sorted Array          :: " + Arrays.stream(arr).boxed().sorted().collect(Collectors.toList()));
        System.out.println("Sorted Array Reversed :: " + Arrays.stream(arr).boxed().sorted(Comparator.comparing(Integer::intValue).reversed()).collect(Collectors.toList()));

        int idx = arr.length - 2; // Second Smallest : Since Array Index Starts with Zero
        Integer secondSmallestint = Arrays.stream(arr).boxed().sorted(Comparator.comparing(Integer::intValue).reversed()).collect(Collectors.toList()).get(idx);
        System.out.println("second smallest element is: " + secondSmallestint);
    }
}

/*
 https://www.geeksforgeeks.org/to-find-smallest-and-second-smallest-element-in-an-array/
*/