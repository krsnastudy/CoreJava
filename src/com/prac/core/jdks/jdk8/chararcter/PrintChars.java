package com.prac.core.jdks.jdk8.chararcter;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrintChars {
    public static void main(String[] args) {
        int range = new Random().nextInt(0, 9999);
        System.out.println("Random Range: " + range + "\n");

        List<String> collection = IntStream.rangeClosed(0, range)
                .mapToObj(m -> "(" + m + ") --> " + (char) m)
                .collect(Collectors.toList());

//        System.out.println("Collection: " + collection);

        /************/
        String teluguWords =
                IntStream.rangeClosed(3077, 3204)
                        .mapToObj(m -> (char) m)
                        .map(String::valueOf)
                        .collect(Collectors.joining(" "));

        System.out.println("Telugu Words ::  " + teluguWords);
    }
}

// Telugu --> 3077 -- 3204
// Kannada --> 3205 -- 3332
