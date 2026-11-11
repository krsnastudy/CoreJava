package com.prac.core.jdks.jdk5.design.gof.structural;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/** PROXY: stand-in controlling access (caching/security) + JDK dynamic proxy (what Spring AOP uses). */
public class ProxyDemo {

    interface AccountService { double balance(String acc); }

    static class RealAccountService implements AccountService {
        public double balance(String acc) { System.out.println("  (DB hit for " + acc + ")"); return 12345.67; }
    }

    /** Static caching/protection proxy. */
    static class CachingProxy implements AccountService {
        private final AccountService target; private final Map<String, Double> cache = new HashMap<>();
        CachingProxy(AccountService t) { this.target = t; }
        public double balance(String acc) { return cache.computeIfAbsent(acc, target::balance); }
    }

    /** Dynamic proxy - one handler for any interface. */
    @SuppressWarnings("unchecked")
    static <T> T timing(T target, Class<T> iface) {
        InvocationHandler h = (proxy, method, a) -> {
            long t0 = System.nanoTime();
            try { return method.invoke(target, a); }
            finally { System.out.println("  [timing] " + method.getName() + " took " + (System.nanoTime() - t0) / 1000 + " us"); }
        };
        return (T) Proxy.newProxyInstance(iface.getClassLoader(), new Class<?>[]{iface}, h);
    }

    public static void main(String[] args) {
        AccountService cached = new CachingProxy(new RealAccountService());
        System.out.println(cached.balance("A1"));
        System.out.println(cached.balance("A1"));   // served from cache, no DB hit

        AccountService timed = timing(new RealAccountService(), AccountService.class);
        System.out.println(timed.balance("A2"));
    }
}
