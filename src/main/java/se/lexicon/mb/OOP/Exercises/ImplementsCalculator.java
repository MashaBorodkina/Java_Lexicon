package se.lexicon.mb.OOP.Exercises;

public class ImplementsCalculator implements Calculator {
    @Override
    public int add (int a, int b) {
        return a + b;
    }
    @Override
    public int dev (int a, int b) {
        return a/b;
    }
    @Override
    public int sub (int a, int b) {
        return a-b;
    }
    @Override
    public int mult (int a, int b) {
        return a*b;
    }

}
