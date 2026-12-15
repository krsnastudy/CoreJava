package com.prac.core.problem.companies.wipro.jun2021;

import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.Collectors;

public class SpiralMatrixStreams {

    static String spiral(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return "";
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int rings = (Math.min(rows, cols) + 1) / 2;

        return IntStream.range(0, rings)
                .boxed()
                .flatMap(layer -> {
                    int top = layer;
                    int bottom = rows - 1 - layer;
                    int left = layer;
                    int right = cols - 1 - layer;

                    // Top edge: left to right
                    Stream<int[]> topEdge = IntStream.rangeClosed(left, right)
                            .mapToObj(col -> new int[]{top, col});

                    // Right edge: top to bottom, excluding the top corner
                    Stream<int[]> rightEdge = IntStream.range(top + 1, bottom + 1)
                            .mapToObj(row -> new int[]{row, right});

                    // Bottom edge: right to left, excluding the right corner
                    Stream<int[]> bottomEdge = bottom > top
                            ? IntStream.iterate(right - 1, col -> col >= left, col -> col - 1)
                                    .mapToObj(col -> new int[]{bottom, col})
                            : Stream.empty();

                    // Left edge: bottom to top, excluding both corners
                    Stream<int[]> leftEdge = left < right
                            ? IntStream.iterate(bottom - 1, row -> row > top, row -> row - 1)
                                    .mapToObj(row -> new int[]{row, left})
                            : Stream.empty();

                    return Stream.concat(
                            Stream.concat(topEdge, rightEdge),
                            Stream.concat(bottomEdge, leftEdge));
                })
                .mapToInt(position -> matrix[position[0]][position[1]])
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" "));
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9, 10, 11, 12}
        };

        System.out.println(spiral(matrix));
    }
}

/*
    how you can print a matrix in spiral form
**/