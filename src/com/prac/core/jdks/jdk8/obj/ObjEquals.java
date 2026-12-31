package com.prac.core.jdks.jdk8.obj;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ObjEquals {
    public static void main(String[] args) {
        BiConsumer<Employee, String> empObj = (e, x) -> System.out.println(x + " Emp# " + e.geteNumber() + " Hashcode :: " + e.hashCode());
        Consumer line = System.out::println;

        Employee e1 = new Employee("CV", "RK", 1, 1000000, 560037);
        Employee e2 = new Employee("CV", "RK", 1, 1000000, 560037);
        Employee e3 = new Employee("CV", "RK", 1, 1000000, 521301);

        System.out.println("-------------HashCodes------------");
        empObj.accept(e1, "e1");
        empObj.accept(e2, "e2");
        empObj.accept(e3, "e3");
        line.accept("");

        System.out.println("e1.equals(e2) --> " + e1.equals(e2));
        System.out.println("e1.equals(e3) --> " + e1.equals(e3));

        Map<Employee, Integer> map = new HashMap<>();
        map.put(e1, 1);
        map.put(e2, 1);
        map.put(e2, 1);
        map.put(e3, 1);

        System.out.println("\nAdding to Map :: ");
        map.entrySet().stream().forEach(System.out::println);

        line.accept("");

        map.entrySet().stream().forEach(e -> {
            System.out.println("Employee : " + e.getValue() + " --> HashCode :: " + e.getKey().hashCode());
        });

        line.accept("");
        map.entrySet().stream()
                .forEach(entry -> {
                    System.out.println(entry.getValue() + " --> " + entry.getKey());
                });
    }
}
