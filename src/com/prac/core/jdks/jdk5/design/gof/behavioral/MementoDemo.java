package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.ArrayDeque;
import java.util.Deque;

/** MEMENTO: snapshot an object's state to restore later without breaking encapsulation. */
public class MementoDemo {

    static class LoanForm {
        private String name = ""; private double amount;
        void fill(String name, double amount) { this.name = name; this.amount = amount; }
        Snapshot save() { return new Snapshot(name, amount); }
        void restore(Snapshot s) { this.name = s.name(); this.amount = s.amount(); }
        public String toString() { return "LoanForm[" + name + ", " + amount + "]"; }
        record Snapshot(String name, double amount) {}     // the memento (immutable)
    }

    public static void main(String[] args) {
        LoanForm form = new LoanForm();
        Deque<LoanForm.Snapshot> history = new ArrayDeque<>();   // caretaker

        form.fill("Krishna", 100000); history.push(form.save());
        form.fill("Krishna", 900000); history.push(form.save());
        form.fill("WRONG", -1);
        System.out.println("current : " + form);

        form.restore(history.pop());        // undo to the latest good snapshot
        System.out.println("restored: " + form);
        form.restore(history.pop());        // undo once more
        System.out.println("restored: " + form);
    }
}
