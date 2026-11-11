package com.prac.core.jdks.jdk5.design.gof.behavioral;

/** STATE: behaviour changes with internal state; each state is a class. */
public class StateDemo {

    interface AccountState {
        AccountState withdraw(Account a, double amt);
        AccountState freeze();
        AccountState unfreeze();
        String name();
    }

    static class Active implements AccountState {
        public AccountState withdraw(Account a, double amt) {
            if (amt > a.balance) { System.out.println("  insufficient funds"); return this; }
            a.balance -= amt; System.out.println("  withdrew " + amt + ", balance " + a.balance); return this;
        }
        public AccountState freeze() { return new Frozen(); }
        public AccountState unfreeze() { System.out.println("  already active"); return this; }
        public String name() { return "ACTIVE"; }
    }
    static class Frozen implements AccountState {
        public AccountState withdraw(Account a, double amt) { System.out.println("  DENIED: account frozen"); return this; }
        public AccountState freeze() { return this; }
        public AccountState unfreeze() { return new Active(); }
        public String name() { return "FROZEN"; }
    }

    static class Account {
        double balance = 1000; AccountState state = new Active();
        void withdraw(double amt) { state = state.withdraw(this, amt); }
        void freeze() { state = state.freeze(); System.out.println("  -> " + state.name()); }
        void unfreeze() { state = state.unfreeze(); System.out.println("  -> " + state.name()); }
    }

    public static void main(String[] args) {
        Account a = new Account();
        a.withdraw(200);
        a.freeze();
        a.withdraw(100);
        a.unfreeze();
        a.withdraw(100);
    }
}
