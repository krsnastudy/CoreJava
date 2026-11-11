package com.prac.core.jdks.jdk5.design.gof.structural;

import java.math.BigDecimal;

/** ADAPTER: make an incompatible legacy interface fit the one clients expect. */
public class AdapterDemo {

    /** Target interface our app uses. */
    interface PaymentGateway { String pay(String account, BigDecimal amount); }

    /** Adaptee: legacy SOAP-style gateway with a different API. */
    static class LegacySoapGateway {
        String sendXml(String xml) { return "SOAP-OK <- " + xml; }
    }

    static class SoapGatewayAdapter implements PaymentGateway {
        private final LegacySoapGateway legacy = new LegacySoapGateway();
        public String pay(String account, BigDecimal amount) {
            String xml = "<pay><acc>" + account + "</acc><amt>" + amount + "</amt></pay>";
            return legacy.sendXml(xml);
        }
    }

    public static void main(String[] args) {
        PaymentGateway gw = new SoapGatewayAdapter();
        System.out.println(gw.pay("ACC-1001", new BigDecimal("750.50")));
    }
}
