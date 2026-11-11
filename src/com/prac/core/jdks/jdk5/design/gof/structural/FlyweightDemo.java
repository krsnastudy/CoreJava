package com.prac.core.jdks.jdk5.design.gof.structural;

import java.util.HashMap;
import java.util.Map;

/** FLYWEIGHT: share immutable intrinsic state (instrument data) across many orders. */
public class FlyweightDemo {

    /** Intrinsic, shared. */
    record Instrument(String isin, String name, String exchange) {}

    static class InstrumentFactory {
        private static final Map<String, Instrument> CACHE = new HashMap<>();
        static Instrument get(String isin, String name, String exchange) {
            return CACHE.computeIfAbsent(isin, k -> { System.out.println("creating flyweight " + isin); return new Instrument(isin, name, exchange); });
        }
        static int size() { return CACHE.size(); }
    }

    /** Extrinsic state (qty, side) lives in the order, not the flyweight. */
    record Order(Instrument instrument, int qty, String side) {}

    public static void main(String[] args) {
        Order[] orders = new Order[1000];
        for (int i = 0; i < orders.length; i++) {
            orders[i] = new Order(InstrumentFactory.get("INE009A01021", "Infosys", "NSE"), i + 1, i % 2 == 0 ? "BUY" : "SELL");
        }
        System.out.println("orders = " + orders.length + ", distinct Instrument objects = " + InstrumentFactory.size());
        System.out.println("same reference? " + (orders[0].instrument() == orders[999].instrument()));
    }
}
