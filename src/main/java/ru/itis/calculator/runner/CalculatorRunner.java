package ru.itis.calculator.runner;

import ru.itis.calculator.io.InputReader;
import ru.itis.calculator.service.CalculatorService;

public class CalculatorRunner {

    private final CalculatorService calculatorService;
    private final InputReader reader;

    public CalculatorRunner(CalculatorService calculatorService, InputReader reader) {
        this.calculatorService = calculatorService;
        this.reader = reader;
    }

    public void run() {
        while (true) {
            try {
                System.out.println("enter exit to stop");
                String expression = reader.read();

                if (expression.equalsIgnoreCase("exit")) {
                    System.out.println("goodbye!");
                    break;
                }

                System.out.println("result: " + calculatorService.calculate(expression) + "\n");
            } catch (IllegalArgumentException e) {
                System.out.println("error - " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("unknown error: " + e.getMessage() + "\n");
            }
        }
    }
}
