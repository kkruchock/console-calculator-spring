package ru.itis.calculator.parser;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ExpressionParserImpl implements ExpressionParser {

    @Override
    public List<String> parse(String expression) {
        List<String> tokens = new ArrayList<>();
        String exprWithoutTab = expression.replaceAll("\\s+", "");

        StringBuilder currentEl = new StringBuilder();
        for (int i = 0; i < exprWithoutTab.length(); i++) {
            char c = exprWithoutTab.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                currentEl.append(c);
            } else {
                if (currentEl.length() > 0) {
                    tokens.add(currentEl.toString());
                    currentEl = new StringBuilder();
                }

                if (c == '+' || c == '-' || c == '*' || c == '/' ||
                        c == '(' || c == ')') {
                    tokens.add(String.valueOf(c));
                }

            }
        }
        if (!currentEl.isEmpty()) {
            tokens.add(currentEl.toString());
        }
        return tokens;
    }
}
