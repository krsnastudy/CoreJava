package com.prac.core.jdks.jdk8.map.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Always returns the same hash code, forcing all objects into one bucket
    @Override
    public int hashCode() {
        return 1;
    }

    // equals() still properly distinguishes different objects
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name);
    }
}

public class ConstantHashDemo {
    public static void main(String[] args) {
        Map<Employee, String> map = new HashMap<>();

        Employee emp1 = new Employee(101, "Alice");
        Employee emp2 = new Employee(102, "Bob");
        Employee emp1Duplicate = new Employee(101, "Alice");

        // All three are routed to the same bucket because hashCode() == 1
        map.put(emp1, "Engineering");
        map.put(emp2, "Marketing");
        
        // HashMap uses equals() inside the bucket to detect emp1Duplicate matches emp1
        map.put(emp1Duplicate, "Lead Engineering");

        // Output confirms data integrity is preserved, despite poor performance
        System.out.println("Total entries: " + map.size()); // Outputs: 2
        System.out.println("Alice's role: " + map.get(emp1)); // Outputs: Lead Engineering
        System.out.println("Bob's role: " + map.get(emp2));   // Outputs: Marketing
    }
}
