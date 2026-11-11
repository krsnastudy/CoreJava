package com.prac.core.jdks.jdk5.design.gof.behavioral;

import java.util.ArrayDeque;
import java.util.Deque;

/** COMMAND: encapsulate a request as an object -> queue, log, undo. */
public class CommandDemo {

    static class Account {
        double balance;
        void deposit(double a) { balance += a; }
        void withdraw(double a) { balance -= a; }
    }

    interface Command { void execute(); void undo(); }

    static class DepositCommand implements Command {
        private final Account acc; private final double amt;
        DepositCommand(Account acc, double amt) { this.acc = acc; this.amt = amt; }
        public void execute() { acc.deposit(amt); }
        public void undo() { acc.withdraw(amt); }
    }
    static class WithdrawCommand implements Command {
        private final Account acc; private final double amt;
        WithdrawCommand(Account acc, double amt) { this.acc = acc; this.amt = amt; }
        public void execute() { acc.withdraw(amt); }
        public void undo() { acc.deposit(amt); }
    }

    static class Invoker {
        private final Deque<Command> history = new ArrayDeque<>();
        void run(Command c) { c.execute(); history.push(c); }
        void undoLast() { if (!history.isEmpty()) history.pop().undo(); }
    }

    public static void main(String[] args) {
        Account acc = new Account(); Invoker inv = new Invoker();
        inv.run(new DepositCommand(acc, 1000));
        inv.run(new WithdrawCommand(acc, 300));
        System.out.println("balance after ops = " + acc.balance);   // 700
        inv.undoLast();
        System.out.println("balance after undo = " + acc.balance);  // 1000
    }
}
