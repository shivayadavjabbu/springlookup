package com.lookup.springlookup.configlab;

public class B {

	 private final A a;

    public B(A a) {
        this.a = a;
        System.out.println("B created -> " + this);
        System.out.println("A inside B -> " + a);
    }
}
