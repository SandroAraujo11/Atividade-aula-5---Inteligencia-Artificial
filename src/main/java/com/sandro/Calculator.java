package com.sandro;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int div(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("div by zero");
        return a / b;
    }
}