package org.example;



public class CalculatorService {

    public int add(int a, int b) {
        return a + b;
    }

    public int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Division by zero");
        return a / b;
    }

    public void slowOperation() throws InterruptedException {

        throw new InterruptedException();
    }
}
