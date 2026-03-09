package ru.itis.calculator.parser;

import java.util.List;

public interface ExpressionParser {

    List<String> parse(String expression);

}