package com.prac.core.problem.companies.lastminute;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PairOfElements {

	public static void main(String[] args) {
		int arr1[] = { -5, 1, -40, 20, 6, 8, 7 };
		int sum1 = 15;
		findSum(arr1, sum1);
		
		int arr2[] = {-5, 4, -2, 16, 8, 9};
		int sum2 = 15;
		findSum(arr2, sum2);

		int[] arr3 = Stream.iterate(1, n -> n + 1)
				.limit(10)
				.map(m -> new Random().nextInt(1, 14))
				.collect(Collectors.toList())
				.stream().mapToInt(Integer::intValue).toArray();
		findSum_jdk8(arr3, new Random().nextInt(5, 20));

	}

	static void findSum(int A[], int x) {
		int size = A.length;
		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < (size - 1); i++) {
			for (int j = (i + 1); j < size; j++) {
				if (A[i] + A[j] == x) {
//					System.out.println("Pair with a given sum " + x + " is (" + A[i] + ", " + A[j] + ")");
					map.put(A[i], A[j]);
				}
			}
		}

		if (map.isEmpty()) {
			System.out.println("false (There is no pair of elements whose sum is equal to "+x+")");
		} else {
			System.out.println("true "+map+" are the pairs with sum "+x);
		}
	}

	static void findSum_jdk8(int[] A, int x) {

		System.out.println("\nArray Elements :: "+ Arrays.toString(A)+"\t Sum :: "+x);

		Map<Integer, Integer> map = IntStream.range(0, A.length - 1)
				.boxed()      														   // i = 0 .. size-2
				.flatMap(i -> IntStream.range(i + 1, A.length)                 // j = i+1 .. size-1
						.filter(j -> A[i] + A[j] == x)                            // same condition
						.mapToObj(j -> new int[]{A[i], A[j]}))                    // the pair
				.collect(Collectors.toMap(
						p -> p[0],                                               // key   = A[i]
						p -> p[1],                                               // value = A[j]
						(first, second) -> second));                   // same as map.put: last one wins

		System.out.println(map.isEmpty()
				? "false (There is no pair of elements whose sum is equal to " + x + ")"
				: "true " + map + " are the pairs with sum " + x);
	}
}

/*
true {-5=20, 8=7} are the pairs with sum 15
false (There is no pair of elements whose sum is equal to 15)
 */


/*		
Input: A[] = {-5, 1, -40, 20, 6, 8, 7} Target: 15
Output: true ( 7, 8 and -5, 20 are the pairs with sum 15)

Input: A[] = {-5, 4, -2, 16, 8, 9} Target: 15
Output: false (There is no pair of elements whose sum is equal to 15)
*/