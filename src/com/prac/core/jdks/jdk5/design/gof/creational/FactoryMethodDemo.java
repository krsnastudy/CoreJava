package com.prac.core.jdks.jdk5.design.gof.creational;

import java.math.BigDecimal;

/** FACTORY METHOD: subclasses decide which product to create. */
public class FactoryMethodDemo {

    interface PaymentProcessor { String process(BigDecimal amount); }

    static class UpiProcessor implements PaymentProcessor {
        public String process(BigDecimal a) { return "UPI paid " + a; }
    }
    static class CardProcessor implements PaymentProcessor {
        public String process(BigDecimal a) { return "CARD paid " + a + " (3DS verified)"; }
    }

    /** Creator: template uses the factory method. */
    static abstract class PaymentService {
        protected abstract PaymentProcessor createProcessor();   // the factory method
        String pay(BigDecimal amount) {
            PaymentProcessor p = createProcessor();
            return p.process(amount);
        }
    }
    static class UpiService extends PaymentService {
        protected PaymentProcessor createProcessor() { return new UpiProcessor(); }
    }
    static class CardService extends PaymentService {
        protected PaymentProcessor createProcessor() { return new CardProcessor(); }
    }

    public static void main(String[] args) {
        PaymentService[] services = { new UpiService(), new CardService() };
        for (PaymentService s : services) System.out.println(s.pay(new BigDecimal("2500.00")));
    }
}
