package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/** INTERPRETER: grammar as classes. Here: postfix formulas with variables, e.g. "principal rate * 100 /". */
public class InterpreterDemo {

    interface Expr { double eval(Map<String, Double> ctx); }

    record Num(double v) implements Expr { public double eval(Map<String, Double> c) { return v; } }
    record Var(String name) implements Expr { public double eval(Map<String, Double> c) { return c.get(name); } }
    record Add(Expr l, Expr r) implements Expr { public double eval(Map<String, Double> c) { return l.eval(c) + r.eval(c); } }
    record Sub(Expr l, Expr r) implements Expr { public double eval(Map<String, Double> c) { return l.eval(c) - r.eval(c); } }
    record Mul(Expr l, Expr r) implements Expr { public double eval(Map<String, Double> c) { return l.eval(c) * r.eval(c); } }
    record Div(Expr l, Expr r) implements Expr { public double eval(Map<String, Double> c) { return l.eval(c) / r.eval(c); } }

    static Expr parse(String postfix) {
        Deque<Expr> stack = new ArrayDeque<>();
        for (String tok : postfix.trim().split("\\s+")) {
            switch (tok) {
                case "+", "-", "*", "/" -> {
                    Expr r = stack.pop(), l = stack.pop();
                    stack.push(switch (tok) {
                        case "+" -> new Add(l, r);
                        case "-" -> new Sub(l, r);
                        case "*" -> new Mul(l, r);
                        default -> new Div(l, r);
                    });
                }
                default -> stack.push(tok.matches("-?\\d+(\\.\\d+)?") ? new Num(Double.parseDouble(tok)) : new Var(tok));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        Expr simpleInterest = parse("principal rate * years * 100 /");
        Map<String, Double> ctx = Map.of("principal", 100000.0, "rate", 8.5, "years", 3.0);
        System.out.println("Simple interest = " + simpleInterest.eval(ctx));    // 25500.0
        System.out.println("(2+3)*4 = " + parse("2 3 + 4 *").eval(Map.of()));    // 20.0
    }
}
