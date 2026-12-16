package test.java;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test1 {
    public static void main(String[] args) {
//        List<Employee> list = EmployeeData.getEmployeeData(10);
//        System.out.println("employeeData :: " + list.size());

        Supplier<Integer> limit = () -> new Random().nextInt(9, 99);
        Supplier<Integer> range = () -> new Random().nextInt(9, 999);

        ArrayList<Integer> collect = IntStream.rangeClosed(1, limit.get())
                .boxed()
                .map(m -> new Random().nextInt(9, range.get()))
                .filter(f -> f % 2 != 0)
                .distinct()
                .sorted()
//                .sorted(Comparator.comparing(Integer::intValue).reversed())
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println(collect);

        IntStream.rangeClosed(1, limit.get())
                .boxed()
                .map(m -> new Random().nextInt(9, range.get()))
                .collect(Collectors.partitioningBy(p -> p % 2 == 0))
                .entrySet().stream()
                .forEach(e -> {
                    System.out.println(e.getKey() + " --> " + e.getValue().stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
                });
    }
}