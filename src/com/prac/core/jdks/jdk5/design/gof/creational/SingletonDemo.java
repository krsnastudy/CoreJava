package com.prac.core.jdks.jdk5.design.gof.creational;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** SINGLETON: exactly one instance, global access point. Three flavours. */
public class SingletonDemo {

    /** 1. Enum singleton - safest (serialization + reflection proof). */
    enum ConfigRegistry {
        INSTANCE;
        private final Map<String, String> props = new ConcurrentHashMap<>();
        void put(String k, String v) { props.put(k, v); }
        String get(String k) { return props.get(k); }
    }

    /** 2. Initialization-on-demand holder - lazy + thread-safe without locks. */
    static final class HolderSingleton {
        private HolderSingleton() { System.out.println("HolderSingleton created"); }
        private static class Holder { static final HolderSingleton INSTANCE = new HolderSingleton(); }
        static HolderSingleton getInstance() { return Holder.INSTANCE; }
    }

    /** 3. Double-checked locking - needs volatile. */
    static final class DclSingleton {
        private static volatile DclSingleton instance;
        private DclSingleton() { System.out.println("DclSingleton created"); }
        static DclSingleton getInstance() {
            if (instance == null) {
                synchronized (DclSingleton.class) {
                    if (instance == null) instance = new DclSingleton();
                }
            }
            return instance;
        }
    }

    public static void main(String[] args) {
        ConfigRegistry.INSTANCE.put("env", "UAT");
        System.out.println("Enum config env = " + ConfigRegistry.INSTANCE.get("env"));
        System.out.println("Holder same instance? " + (HolderSingleton.getInstance() == HolderSingleton.getInstance()));
        System.out.println("DCL same instance?    " + (DclSingleton.getInstance() == DclSingleton.getInstance()));
    }
}
