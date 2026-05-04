package application;
import static application.EquationOperations.infixToPostfix;
import static application.EquationOperations.postfixToPrefix;
import static application.EquationOperations.evaluate;

public class Equation {

	public static final int IN2POST = 0;
	public static final int POST2PRE = 1;

	private final String equation;
	private String toEquation;
	private float evaluate;

	public Equation(String equation , int type) {
		this.equation = equation.trim();
		switch ( type ) {  //Switch based on the specified type of conversion

		case IN2POST: 
			this.toEquation = infixToPostfix(this.equation).trim(); 
			this.evaluate = evaluate(this.toEquation);
			break;

		case POST2PRE:
			this.toEquation = postfixToPrefix(equation).trim();// after convert store it in the toEquation field
			this.evaluate = evaluate(this.equation); //Evaluate the postfix expression and store the result in the evaluate field
			break;
		}
	}

	@Override
	public String toString() {
		return equation + " >>> " + toEquation + " >>> " + evaluate;
	}

}
