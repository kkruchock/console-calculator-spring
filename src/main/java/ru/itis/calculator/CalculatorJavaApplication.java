package ru.itis.calculator;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.itis.calculator.io.InputReader;
import ru.itis.calculator.runner.CalculatorRunner;
import ru.itis.calculator.service.CalculatorService;

@Configuration
@ComponentScan("ru.itis.calculator")
public class CalculatorJavaApplication {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(CalculatorJavaApplication.class)) {

            CalculatorService calculatorService = context.getBean(CalculatorService.class);
            InputReader reader = context.getBean(InputReader.class);

            new CalculatorRunner(calculatorService, reader).run();
        }
    }
}