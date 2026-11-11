package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.ArrayList;
import java.util.List;

/** MEDIATOR: colleagues talk only to the mediator (trading desk), never to each other. */
public class MediatorDemo {

    interface Desk { void broadcast(String from, String msg); void register(Trader t); }

    static class TradingDesk implements Desk {
        private final List<Trader> traders = new ArrayList<>();
        public void register(Trader t) { traders.add(t); }
        public void broadcast(String from, String msg) {
            for (Trader t : traders) if (!t.name.equals(from)) t.receive(from, msg);
        }
    }

    static class Trader {
        final String name; private final Desk desk;
        Trader(String name, Desk desk) { this.name = name; this.desk = desk; desk.register(this); }
        void send(String msg) { System.out.println(name + " sends: " + msg); desk.broadcast(name, msg); }
        void receive(String from, String msg) { System.out.println("   " + name + " got from " + from + ": " + msg); }
    }

    public static void main(String[] args) {
        Desk desk = new TradingDesk();
        Trader a = new Trader("Asha", desk), b = new Trader("Ben", desk), c = new Trader("Chen", desk);
        a.send("Selling 1000 INFY @1500");
        c.send("Buying 500 INFY @1499");
    }
}
