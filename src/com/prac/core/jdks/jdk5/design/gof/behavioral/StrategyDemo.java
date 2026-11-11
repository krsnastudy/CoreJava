package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** STRATEGY: interchangeable algorithms behind one interface. */
public class StrategyDemo {

    @FunctionalInterface
    interface InterestStrategy { BigDecimal interest(BigDecimal principal, BigDecimal ratePct, int years); }

    static final InterestStrategy SIMPLE = (p, r, y) ->
            p.multiply(r).multiply(BigDecimal.valueOf(y)).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

    static final InterestStrategy COMPOUND = (p, r, y) -> {
        BigDecimal factor = BigDecimal.ONE.add(r.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP));
        return p.multiply(factor.pow(y)).subtract(p).setScale(2, RoundingMode.HALF_UP);
    };

    static class InterestCalculator {
        private InterestStrategy strategy;
        InterestCalculator(InterestStrategy s) { this.strategy = s; }
        void setStrategy(InterestStrategy s) { this.strategy = s; }   // swap at runtime
        BigDecimal calc(BigDecimal p, BigDecimal r, int y) { return strategy.interest(p, r, y); }
    }

    public static void main(String[] args) {
        BigDecimal p = new BigDecimal("100000"), r = new BigDecimal("8");
        InterestCalculator calc = new InterestCalculator(SIMPLE);
        System.out.println("Simple   3y: " + calc.calc(p, r, 3));
        calc.setStrategy(COMPOUND);
        System.out.println("Compound 3y: " + calc.calc(p, r, 3));
    }
}
