package ru.itis.calculator.io;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleInputReader implements InputReader {

    private final Scanner scanner;

    public ConsoleInputReader() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public String read() {
        System.out.print("enter the expression: ");
        return scanner.nextLine();
    }
}