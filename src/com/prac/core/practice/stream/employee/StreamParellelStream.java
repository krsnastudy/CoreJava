package com.prac.core.practice.stream.employee;

import com.prac.core.jdks.jdk8.stream.employee.data.Employee;
import com.prac.core.jdks.jdk8.stream.employee.data.EmployeeExt;
import com.prac.core.jdks.jdk8.stream.employee.data.PopulateEmpData;
import com.prac.core.jdks.jdk8.util.CoreUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamParellelStream {
    public static void main(String[] args) {
        System.out.println("StreamParellelStream UUID :: " + CoreUtil.getUUID());
        int noOfRecords = new Random().nextInt(1000000, 9999999); // How many records you want
        PopulateEmpData exec = new PopulateEmpData();
        List<EmployeeExt> emplList = exec.populateEmployeeMoreDetails(noOfRecords);
        System.out.println("No. Of records: " + emplList.size() + "\n");

        Function<List<EmployeeExt>, BigDecimal> formatSalStream = employees -> BigDecimal.valueOf(employees.stream().collect(Collectors.summarizingDouble(Employee::geteSal)).getAverage()).setScale(2, RoundingMode.HALF_UP);
        Function<List<EmployeeExt>, BigDecimal> formatSalParStream = employees -> BigDecimal.valueOf(employees.parallelStream().collect(Collectors.summarizingDouble(Employee::geteSal)).getAverage()).setScale(2, RoundingMode.HALF_UP);

        Instant startDate;

        /***** Stream ********/
        startDate = Instant.now();
        emplList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment))
                .entrySet().stream()
                .forEach(e -> {
                    System.out.println(
                            e.getKey() + " Department Average Salary is :: " + formatSalStream.apply(e.getValue()));
                });
        System.out.println("Stream Processor took " + CoreUtil.getProcessTimeInMillis(startDate) + " ms");

        System.out.println("\n--------------------------------------------\n");

        /***** ParellelStream ********/
        startDate = Instant.now();
        emplList.parallelStream()
                .collect(Collectors.groupingBy(Employee::getDepartment))
                .entrySet().parallelStream()
                .forEach(e -> {
                    System.out.println(e.getKey() + " Department Average Salary is :: " + formatSalParStream.apply(e.getValue()));
                });
        System.out.println("ParellelStream Processor took " + CoreUtil.getProcessTimeInMillis(startDate) + " ms");
    }
}