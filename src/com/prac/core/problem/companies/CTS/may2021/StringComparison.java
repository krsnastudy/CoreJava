package com.prac.core.problem.companies.CTS.may2021;

import java.util.function.BiPredicate;

public class StringComparison {
    public static void main(String[] args) {
        String s1 = "a";
        String s2 = new String(s1);
        String s3 = s1;

        BiPredicate<String, String> sameReference = (a, b) -> a == b;
        BiPredicate<String, String> sameContent = (a, b) -> a.equals(b);

        System.out.println(sameReference.test(s1, s2)); // false
        System.out.println(sameReference.test(s1, s3)); // true
        System.out.println(sameContent.test(s1, s3));   // true

        System.out.println("Statement :: " +(sameReference.test(s1, s2) ? sameReference.test(s1, s3) : sameContent.test(s1, s3)));
    }
}


/*
    String s1= ""a"";
    String s2 = new String(s1);
    String s3 = s1;
    SOP: s1==s2 ? s1==s3 ? s1.equals(s3)
Can we use lambda in this ?
*/