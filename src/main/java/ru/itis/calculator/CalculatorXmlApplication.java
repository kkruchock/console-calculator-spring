package ru.itis.calculator;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import ru.itis.calculator.io.InputReader;
import ru.itis.calculator.runner.CalculatorRunner;
import ru.itis.calculator.service.CalculatorService;

public class CalculatorXmlApplication {

    public static void main(String[] args) {

        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("spring-config.xml")) {

            CalculatorService calculatorService = context.getBean(CalculatorService.class);
            InputReader reader = context.getBean(InputReader.class);

            new CalculatorRunner(calculatorService, reader).run();
        }
    }
}