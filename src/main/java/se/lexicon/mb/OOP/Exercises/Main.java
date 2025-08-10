package se.lexicon.mb.OOP.Exercises;

public class Main {
    public static void main (String[] args) {
        Calculator calculator = new ImplementsCalculator();
        int result = calculator.toCalculate();
        System.out.println("Result: " + result);

    }
}
