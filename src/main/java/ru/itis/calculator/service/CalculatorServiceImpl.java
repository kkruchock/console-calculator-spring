package ru.itis.calculator.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.itis.calculator.calculation.MathCalculation;
import ru.itis.calculator.parser.ExpressionParser;
import ru.itis.calculator.validator.ExpressionValidator;

import java.util.List;

@Component
public class CalculatorServiceImpl implements CalculatorService {

    private final MathCalculation mathCalculation;
    private final ExpressionParser expressionParser;
    private final ExpressionValidator expressionValidator;

    @Autowired
    public CalculatorServiceImpl(
            MathCalculation mathCalculation,
            ExpressionParser expressionParser,
            ExpressionValidator expressionValidator
    ) {
        this.mathCalculation = mathCalculation;
        this.expressionParser = expressionParser;
        this.expressionValidator = expressionValidator;
    }

    @Override
    public double calculate(String expression) {
        if (!expressionValidator.validate(expression)) {
            throw new IllegalArgumentException("invalid expression: " + expression);
        }

        return mathCalculation.calculate(expressionParser.parse(expression));
    }
}