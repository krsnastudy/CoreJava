package com.prac.core.jdks.jdk5.design.gof.behavioral;

/** CHAIN OF RESPONSIBILITY: pass a request along handlers until one rejects/handles it. */
public class ChainOfResponsibilityDemo {

    record Txn(String customer, double amount, boolean kycDone, boolean suspicious) {}

    static abstract class Validator {
        private Validator next;
        Validator then(Validator n) { this.next = n; return n; }
        final String validate(Txn t) {
            String err = check(t);
            if (err != null) return err;
            return next == null ? "APPROVED" : next.validate(t);
        }
        protected abstract String check(Txn t);   // null = pass
    }
    static class KycValidator extends Validator {
        protected String check(Txn t) { return t.kycDone() ? null : "REJECTED: KYC incomplete"; }
    }
    static class LimitValidator extends Validator {
        protected String check(Txn t) { return t.amount() > 100000 ? "REJECTED: over limit" : null; }
    }
    static class FraudValidator extends Validator {
        protected String check(Txn t) { return t.suspicious() ? "REJECTED: fraud rule hit" : null; }
    }

    public static void main(String[] args) {
        Validator chain = new KycValidator();
        chain.then(new LimitValidator()).then(new FraudValidator());

        System.out.println(chain.validate(new Txn("A", 5000, true, false)));
        System.out.println(chain.validate(new Txn("B", 500000, true, false)));
        System.out.println(chain.validate(new Txn("C", 100, false, false)));
        System.out.println(chain.validate(new Txn("D", 100, true, true)));
    }
}
