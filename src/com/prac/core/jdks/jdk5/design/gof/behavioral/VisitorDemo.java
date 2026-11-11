package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.List;

/** VISITOR: add new operations over a fixed set of types without modifying them (double dispatch). */
public class VisitorDemo {

    interface Visitor<R> { R visit(Bond b); R visit(Equity e); }
    interface Instrument { <R> R accept(Visitor<R> v); }

    record Bond(String name, double face, double couponPct) implements Instrument {
        public <R> R accept(Visitor<R> v) { return v.visit(this); }
    }
    record Equity(String symbol, int qty, double price) implements Instrument {
        public <R> R accept(Visitor<R> v) { return v.visit(this); }
    }

    /** Operation 1: market value. */
    static class ValuationVisitor implements Visitor<Double> {
        public Double visit(Bond b) { return b.face(); }
        public Double visit(Equity e) { return e.qty() * e.price(); }
    }
    /** Operation 2: risk label. */
    static class RiskVisitor implements Visitor<String> {
        public String visit(Bond b) { return b.name() + " -> LOW risk (coupon " + b.couponPct() + "%)"; }
        public String visit(Equity e) { return e.symbol() + " -> HIGH risk (market exposure)"; }
    }

    public static void main(String[] args) {
        List<Instrument> book = List.of(new Bond("GSEC-2030", 100000, 7.1), new Equity("INFY", 100, 1500));
        double total = 0;
        for (Instrument i : book) {
            total += i.accept(new ValuationVisitor());
            System.out.println(i.accept(new RiskVisitor()));
        }
        System.out.println("Total value = " + total);
    }
}
