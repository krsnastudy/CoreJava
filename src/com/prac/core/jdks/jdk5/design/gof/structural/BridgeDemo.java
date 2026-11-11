package com.prac.core.jdks.jdk5.design.gof.structural;

/** BRIDGE: decouple abstraction (alert type) from implementation (channel). */
public class BridgeDemo {

    interface MessageSender { void send(String to, String text); }       // implementor
    static class EmailSender implements MessageSender {
        public void send(String to, String text) { System.out.println("EMAIL to " + to + ": " + text); }
    }
    static class SmsSender implements MessageSender {
        public void send(String to, String text) { System.out.println("SMS   to " + to + ": " + text); }
    }

    static abstract class Alert {                                         // abstraction
        protected final MessageSender sender;
        Alert(MessageSender sender) { this.sender = sender; }
        abstract void raise(String to, String detail);
    }
    static class TransactionAlert extends Alert {
        TransactionAlert(MessageSender s) { super(s); }
        void raise(String to, String d) { sender.send(to, "Txn alert: " + d); }
    }
    static class FraudAlert extends Alert {
        FraudAlert(MessageSender s) { super(s); }
        void raise(String to, String d) { sender.send(to, "!!! FRAUD SUSPECTED !!! " + d); }
    }

    public static void main(String[] args) {
        new TransactionAlert(new EmailSender()).raise("krishna@bank.com", "Debit 2,000");
        new FraudAlert(new SmsSender()).raise("+91-9999999999", "Card used abroad");
        new FraudAlert(new EmailSender()).raise("krishna@bank.com", "Card used abroad");
    }
}
