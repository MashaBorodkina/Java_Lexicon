package se.lexicon.mb.OOP.Exercises;
import java.util.Scanner;


public interface Calculator {
    static Scanner scanner = new Scanner(System.in);
    int add(int a, int b);
    int dev(int a, int b);
    int sub(int a, int b);
    int mult (int a, int b);

    default int toCalculate() {
        int total = 0;
        System.out.println("Enter number");
        int inputNumber = scanner.nextInt();
        System.out.println("Enter '+', '-', '*', '/'");
        String inputOperator = scanner.next();
        System.out.println("Enter next number");
        int number = scanner.nextInt();


        switch (inputOperator) {
            case "+":
                total = add (inputNumber, number);
                break;
            case "-":
                total = sub (inputNumber, number);
                break;
            case "*":
                total = mult (inputNumber, number);
                break;
            case "/":
                total = dev (inputNumber, number);
                break;
        }
        return total;
    }

}
