package com.devopscie2;

public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
public void demoIssues(int x) {
        // TODO: remove intentional issues after demo
        int unusedValue = 42;
        if (x == x) {
            System.out.println("Always true");
        }
        String emptyText = null;
        System.out.println(emptyText.length());
    }
}
