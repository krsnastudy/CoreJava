package com.prac.core.jdks.jdk5.design.gof.creational;

import java.math.BigDecimal;

/** ABSTRACT FACTORY: create families of related objects (per region). */
public class AbstractFactoryDemo {

    interface KycVerifier { String verify(String id); }
    interface TaxCalculator { BigDecimal tax(BigDecimal income); }

    interface RegionFactory {
        KycVerifier kyc();
        TaxCalculator tax();
    }

    static class IndiaFactory implements RegionFactory {
        public KycVerifier kyc() { return id -> "PAN/Aadhaar verified for " + id; }
        public TaxCalculator tax() { return inc -> inc.multiply(new BigDecimal("0.30")); }
    }
    static class UsFactory implements RegionFactory {
        public KycVerifier kyc() { return id -> "SSN verified for " + id; }
        public TaxCalculator tax() { return inc -> inc.multiply(new BigDecimal("0.24")); }
    }

    static void onboard(RegionFactory f, String customer, BigDecimal income) {
        System.out.println(f.kyc().verify(customer) + " | tax = " + f.tax().tax(income));
    }

    public static void main(String[] args) {
        onboard(new IndiaFactory(), "Krishna", new BigDecimal("1000000"));
        onboard(new UsFactory(), "John", new BigDecimal("100000"));
    }
}
