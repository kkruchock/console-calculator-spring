package ru.itis.calculator.validator;

import org.springframework.stereotype.Component;

import java.util.Stack;

@Component
public class ExpressionValidatorImpl  implements  ExpressionValidator {

    private static final String VALID_CHARS = "0123456789+-*/(). ";

    @Override
    public boolean validate(String expression) {

        //пустая строка
        if (expression == null || expression.isBlank()) {
            return false;
        }

        //неверный символ
        for (char c: expression.toCharArray()) {
            if  (VALID_CHARS.indexOf(c) == -1) {
                return false;
            }
        }

        //баланс скобок
        if (!hasBalancedParentheses(expression)) {
            return false;
        }

        //правильность чисел с точкой
        if (!hasValidDecimalPoints(expression)) {
            return false;
        }

        //проверка операторов
        return hasValidOperators(expression);
    }

    private boolean hasBalancedParentheses(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char c: expression.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    private boolean hasValidDecimalPoints(String expression) {
        String exprWithoutTab = expression.replaceAll("\\s+", "");

        for (int i = 0; i < exprWithoutTab.length(); i++) {
            char c = exprWithoutTab.charAt(i);

            if (c == '.') {

                if (i == 0 || i == exprWithoutTab.length() - 1) {
                    return false;
                }

                char before = exprWithoutTab.charAt(i - 1);
                char after = exprWithoutTab.charAt(i + 1);

                if (!Character.isDigit(before) || !Character.isDigit(after)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean hasValidOperators(String expression) {
        String exprWithoutTab = expression.replaceAll("\\s+", "");

        char first = exprWithoutTab.charAt(0);
        if (isOperator(first) && first != '-') {
            return false;
        }

        char last = exprWithoutTab.charAt(exprWithoutTab.length() - 1);
        if (isOperator(last)) {
            return false;
        }

        for (int i = 0; i <exprWithoutTab.length() - 1; i++) {
            char cur = exprWithoutTab.charAt(i);
            char next = exprWithoutTab.charAt(i + 1);

            if (isOperator(cur) && isOperator(next)) {
                if (next == '-') {
                    continue;
                }
                return false;
            }
        }
        return true;
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
}