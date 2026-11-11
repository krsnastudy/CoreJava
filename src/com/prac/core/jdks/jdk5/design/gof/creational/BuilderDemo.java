package com.prac.core.jdks.jdk5.design.gof.creational;

import java.math.BigDecimal;

/** BUILDER: step-by-step construction of an immutable object with validation. */
public class BuilderDemo {

    static final class LoanApplication {
        private final String applicant;
        private final BigDecimal amount;
        private final int tenureMonths;
        private final boolean insured;      // optional
        private final String purpose;       // optional

        private LoanApplication(Builder b) {
            this.applicant = b.applicant; this.amount = b.amount;
            this.tenureMonths = b.tenureMonths; this.insured = b.insured; this.purpose = b.purpose;
        }
        @Override public String toString() {
            return "LoanApplication[" + applicant + ", " + amount + ", " + tenureMonths
                    + "m, insured=" + insured + ", purpose=" + purpose + "]";
        }

        static Builder builder(String applicant, BigDecimal amount) { return new Builder(applicant, amount); }

        static final class Builder {
            private final String applicant; private final BigDecimal amount;
            private int tenureMonths = 12; private boolean insured; private String purpose = "GENERAL";
            private Builder(String applicant, BigDecimal amount) { this.applicant = applicant; this.amount = amount; }
            Builder tenureMonths(int m) { this.tenureMonths = m; return this; }
            Builder insured(boolean i) { this.insured = i; return this; }
            Builder purpose(String p) { this.purpose = p; return this; }
            LoanApplication build() {
                if (amount.signum() <= 0) throw new IllegalStateException("amount must be > 0");
                if (tenureMonths < 6) throw new IllegalStateException("min tenure 6 months");
                return new LoanApplication(this);
            }
        }
    }

    public static void main(String[] args) {
        LoanApplication app = LoanApplication.builder("Krishna", new BigDecimal("500000"))
                .tenureMonths(60).insured(true).purpose("HOME").build();
        System.out.println(app);
        try {
            LoanApplication.builder("X", BigDecimal.ZERO).build();
        } catch (IllegalStateException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
    }
}
