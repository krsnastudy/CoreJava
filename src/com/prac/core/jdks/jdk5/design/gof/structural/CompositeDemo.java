package com.prac.core.jdks.jdk5.design.gof.structural;

import java.util.ArrayList;
import java.util.List;

/** COMPOSITE: treat single items and groups uniformly (portfolio tree). */
public class CompositeDemo {

    interface Holding { double value(); void print(String indent); }

    record Stock(String symbol, int qty, double price) implements Holding {
        public double value() { return qty * price; }
        public void print(String indent) { System.out.printf("%s- %s %d @ %.2f = %.2f%n", indent, symbol, qty, price, value()); }
    }

    static class Portfolio implements Holding {
        private final String name; private final List<Holding> children = new ArrayList<>();
        Portfolio(String name) { this.name = name; }
        Portfolio add(Holding h) { children.add(h); return this; }
        public double value() { return children.stream().mapToDouble(Holding::value).sum(); }
        public void print(String indent) {
            System.out.printf("%s+ %s (total %.2f)%n", indent, name, value());
            children.forEach(c -> c.print(indent + "   "));
        }
    }

    public static void main(String[] args) {
        Portfolio equities = new Portfolio("Equities").add(new Stock("INFY", 100, 1500)).add(new Stock("TCS", 50, 3800));
        Portfolio bonds = new Portfolio("Bonds").add(new Stock("GSEC-2030", 200, 100));
        Portfolio all = new Portfolio("Client-Portfolio").add(equities).add(bonds).add(new Stock("CASH", 1, 25000));
        all.print("");
    }
}
