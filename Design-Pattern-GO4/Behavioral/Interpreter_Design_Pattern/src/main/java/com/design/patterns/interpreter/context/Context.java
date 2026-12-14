package com.design.patterns.interpreter.context;

import com.design.patterns.interpreter.expressions.IExpression;
import com.design.patterns.interpreter.expressions.nonterminal.AddExpression;
import com.design.patterns.interpreter.expressions.nonterminal.SubtractExpression;
import com.design.patterns.interpreter.expressions.terminal.NumberExpression;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;

public class Context {

  private static final Map<String, BinaryOperator<IExpression>> OPERATORS =
      Map.of("+", AddExpression::new, "-", SubtractExpression::new);

  public IExpression parseExpression(String expression) {
    String[] tokens = expression.split(" ");
    IExpression result = new NumberExpression(Integer.parseInt(tokens[0]));
    for (int i = 1; i < tokens.length - 1; i += 2) {
      String operator = tokens[i];
      IExpression right = new NumberExpression(Integer.parseInt(tokens[i + 1]));
      result =
          Optional.ofNullable(OPERATORS.get(operator))
              .orElseThrow(
                  () -> new IllegalArgumentException("Unsupported operator: " + operator))
              .apply(result, right);
    }
    return result;
  }
}
