package org.example;

public class TimedIncDecDecorator implements IncDec {

    private final IncDec target;

    public TimedIncDecDecorator(IncDec target) {
        //assign the parameter to local variable
        this.target = target;
    }

    @Override
    public void increment() {
        long start = System.currentTimeMillis();

        //call the objects method 'MyIncDec'
        target.increment();

        long end = System.currentTimeMillis();

        System.out.println(
                "increment() executed in " + (end - start) + " ms"
        );
    }

    @Override
    public void decrement() {
        long start = System.currentTimeMillis();

        //call the objects method 'MyIncDec'
        target.decrement();

        long end = System.currentTimeMillis();

        System.out.println(
                "decrement() executed in " + (end - start) + " ms"
        );
    }
}