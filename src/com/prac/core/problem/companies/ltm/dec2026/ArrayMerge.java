package com.prac.core.problem.companies.ltm.dec2026;

import java.util.Arrays;
import java.util.function.BiConsumer;
import java.util.stream.IntStream;

public class ArrayMerge {
    public static void main(String[] args) {

        BiConsumer<String, int[]> biConsumerPrint = (str, arr) -> System.out.println(str + Arrays.toString(arr));

        int[] arr1 = {1, 2, 3, 0, 0, 0};
        int[] arr2 = {2, 5, 6};

        int[] arr3 = IntStream.concat(Arrays.stream(Arrays.stream(arr1).filter(f -> f > 0).toArray()), Arrays.stream(arr2)).sorted().toArray();

//        System.out.println("Given Array 1 :: " + Arrays.toString(arr1));
//        System.out.println("Given Array 2 :: " + Arrays.toString(arr2));
//        System.out.println("Merged Array  JDK8 :: " + Arrays.toString(arr3));

        biConsumerPrint.accept("Given Array 1 :: ", arr1);
        biConsumerPrint.accept("Given Array 2 :: ", arr2);
        biConsumerPrint.accept("Merged Array  Jdk8 :: ", arr3);

        /** Traditional Way **/

        int[] arr4 = arr1.clone();
        int arr1Length = arr1.length;
        int arr2Length = arr2.length;

        for (int i = arr2Length; i < arr1Length; i++) {
            int idx = i - arr2Length;
            arr4[i] = arr2[idx];
        }
//        System.out.println("Merged Array  JDK5 :: " + Arrays.toString(Arrays.stream(arr4).sorted().toArray()));
        biConsumerPrint.accept("Merged Array  Jdk5 :: ", Arrays.stream(arr4).sorted().toArray());

    }
}
