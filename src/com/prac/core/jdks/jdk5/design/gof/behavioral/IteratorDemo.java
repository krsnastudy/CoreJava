package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** ITERATOR: traverse a collection without exposing its structure. */
public class IteratorDemo {

    record Txn(int id, double amount) {}

    static class Statement implements Iterable<Txn> {
        private final List<Txn> txns = new ArrayList<>();
        void add(Txn t) { txns.add(t); }

        public Iterator<Txn> iterator() {            // oldest -> newest
            return new Iterator<>() {
                int i = 0;
                public boolean hasNext() { return i < txns.size(); }
                public Txn next() { return txns.get(i++); }
            };
        }
        Iterator<Txn> newestFirst() {                // a second traversal strategy
            return new Iterator<>() {
                int i = txns.size() - 1;
                public boolean hasNext() { return i >= 0; }
                public Txn next() { return txns.get(i--); }
            };
        }
    }

    public static void main(String[] args) {
        Statement s = new Statement();
        for (int i = 1; i <= 4; i++) s.add(new Txn(i, i * 100.0));
        System.out.println("Oldest first:");
        for (Txn t : s) System.out.println("  " + t);
        System.out.println("Newest first:");
        for (Iterator<Txn> it = s.newestFirst(); it.hasNext(); ) System.out.println("  " + it.next());
    }
}
