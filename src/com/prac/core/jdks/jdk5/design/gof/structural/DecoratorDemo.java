package com.prac.core.jdks.jdk5.design.gof.structural;

/** DECORATOR: add responsibilities dynamically by wrapping (same interface). */
public class DecoratorDemo {

    interface Notifier { void send(String msg); }

    static class EmailNotifier implements Notifier {
        public void send(String msg) { System.out.println("[EMAIL] " + msg); }
    }

    static abstract class NotifierDecorator implements Notifier {
        protected final Notifier wrapped;
        NotifierDecorator(Notifier wrapped) { this.wrapped = wrapped; }
    }
    static class SmsDecorator extends NotifierDecorator {
        SmsDecorator(Notifier n) { super(n); }
        public void send(String msg) { wrapped.send(msg); System.out.println("[SMS]   " + msg); }
    }
    static class AuditDecorator extends NotifierDecorator {
        AuditDecorator(Notifier n) { super(n); }
        public void send(String msg) { System.out.println("[AUDIT] about to send: " + msg); wrapped.send(msg); }
    }

    public static void main(String[] args) {
        Notifier n = new AuditDecorator(new SmsDecorator(new EmailNotifier()));
        n.send("Your loan is approved");
    }
}
