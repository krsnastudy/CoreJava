package com.prac.core.jdks.jdk5.design.gof.creational;

import java.util.ArrayList;
import java.util.List;

/** PROTOTYPE: create new objects by cloning a pre-configured one (deep copy!). */
public class PrototypeDemo {

    static class TradeTemplate implements Cloneable {
        String instrument; int quantity; List<String> approvers = new ArrayList<>();
        TradeTemplate(String instrument, int quantity) { this.instrument = instrument; this.quantity = quantity; }

        @Override public TradeTemplate clone() {
            try {
                TradeTemplate copy = (TradeTemplate) super.clone();
                copy.approvers = new ArrayList<>(approvers);   // deep copy mutable state
                return copy;
            } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
        }
        @Override public String toString() { return instrument + " x" + quantity + " approvers=" + approvers; }
    }

    public static void main(String[] args) {
        TradeTemplate base = new TradeTemplate("INFY", 100);
        base.approvers.add("Desk Head");

        TradeTemplate t2 = base.clone();
        t2.quantity = 500;
        t2.approvers.add("Risk");

        System.out.println("base : " + base);
        System.out.println("clone: " + t2);
        System.out.println("independent approver lists? " + (base.approvers != t2.approvers));
    }
}
