package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.List;

/** TEMPLATE METHOD: fixed algorithm skeleton, subclasses fill in the steps. */
public class TemplateMethodDemo {

    static abstract class ReportGenerator {
        /** the template - final so the order of steps can't be broken. */
        final String generate(List<String[]> rows) {
            StringBuilder sb = new StringBuilder();
            sb.append(header()).append('\n');
            for (String[] r : rows) sb.append(row(r)).append('\n');
            sb.append(footer(rows.size()));
            return sb.toString();
        }
        protected abstract String header();
        protected abstract String row(String[] cols);
        protected String footer(int count) { return "-- " + count + " rows --"; }   // hook with default
    }

    static class CsvReport extends ReportGenerator {
        protected String header() { return "account,amount"; }
        protected String row(String[] c) { return String.join(",", c); }
    }
    static class HtmlReport extends ReportGenerator {
        protected String header() { return "<tr><th>account</th><th>amount</th></tr>"; }
        protected String row(String[] c) { return "<tr><td>" + c[0] + "</td><td>" + c[1] + "</td></tr>"; }
        @Override protected String footer(int n) { return "<!-- " + n + " rows -->"; }
    }

    public static void main(String[] args) {
        List<String[]> data = List.of(new String[]{"A1", "100"}, new String[]{"A2", "250"});
        System.out.println(new CsvReport().generate(data));
        System.out.println();
        System.out.println(new HtmlReport().generate(data));
    }
}
