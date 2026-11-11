package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** OBSERVER: subject notifies subscribers on change (price ticker). */
public class ObserverDemo {

    interface PriceListener { void onPrice(String symbol, double price); }

    static class StockTicker {
        private final List<PriceListener> listeners = new ArrayList<>();
        void subscribe(PriceListener l) { listeners.add(l); }
        void unsubscribe(PriceListener l) { listeners.remove(l); }
        void publish(String symbol, double price) { listeners.forEach(l -> l.onPrice(symbol, price)); }
    }

    static class AlertService implements PriceListener {
        public void onPrice(String s, double p) { if (p > 1600) System.out.println("ALERT: " + s + " crossed 1600 -> " + p); }
    }

    public static void main(String[] args) {
        StockTicker ticker = new StockTicker();
        ticker.subscribe(new AlertService());
        ticker.subscribe((s, p) -> System.out.println("Dashboard: " + s + " = " + p));   // lambda observer
        Consumer<String> log = m -> System.out.println("LOG " + m);
        ticker.subscribe((s, p) -> log.accept(s + ":" + p));

        ticker.publish("INFY", 1550);
        ticker.publish("INFY", 1625);
    }
}
