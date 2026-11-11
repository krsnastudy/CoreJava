package com.prac.core.jdks.jdk5.design.gof.structural;

/** FACADE: one simple entry point over several complex subsystems. */
public class FacadeDemo {

    static class CreditBureau { int score(String cust) { return 780; } }
    static class KycService { boolean verified(String cust) { return true; } }
    static class DisbursementService { String disburse(String cust, double amt) { return "TXN-" + cust.hashCode() + " disbursed " + amt; } }

    static class LoanFacade {
        private final CreditBureau bureau = new CreditBureau();
        private final KycService kyc = new KycService();
        private final DisbursementService disb = new DisbursementService();

        String applyForLoan(String cust, double amount) {
            if (!kyc.verified(cust)) return "REJECTED: KYC pending";
            if (bureau.score(cust) < 700) return "REJECTED: low credit score";
            return disb.disburse(cust, amount);
        }
    }

    public static void main(String[] args) {
        System.out.println(new LoanFacade().applyForLoan("Krishna", 300000));
    }
}
