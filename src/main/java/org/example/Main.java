package org.example;

public class Main {
    public static void main(String[] args) {
        //Create an object with a 'MyIncDec' object passed
        IncDec counter = new TimedIncDecDecorator(
                new MyIncDec(0)
        );
        //Call increment/decrement method from TimedIncDecDecorator
        counter.increment();
        counter.increment();
        counter.decrement();
    }
}