package com.prac.core.problem.companies.general;

import java.util.HashSet;
import java.util.Set;

public class StringPermutations {

    static void printPermutations(String input) {
        permute(input.toCharArray(), new boolean[input.length()], new StringBuilder());
    }

    private static void permute(
            char[] chars, boolean[] used, StringBuilder current) {

        if (current.length() == chars.length) {
            System.out.println(current);
            return;
        }

        // Avoid choosing the same character more than once at this position.
        Set<Character> chosenAtThisPosition = new HashSet<>();

        for (int i = 0; i < chars.length; i++) {
            if (!used[i] && chosenAtThisPosition.add(chars[i])) {
                used[i] = true;
                current.append(chars[i]);

                permute(chars, used, current);

                current.deleteCharAt(current.length() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        printPermutations("AAB");
    }
}