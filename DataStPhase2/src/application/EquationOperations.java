package application;

public class EquationOperations {

	public static String infixToPostfix(String expression) {
		StringBuilder result = new StringBuilder();
		CursorStack<String> stack = new CursorStack<>();

		String[] data = expression.split(" ");

		for ( String c : data ) {
			try {
				Double.parseDouble(c);
				result.append(c).append(" ");
			} catch ( NumberFormatException e ) { // If the token is not a number (operator or parenthesis)
				switch ( c ) {

				case "(":     // Push an open parenthesis onto the stack
					stack.push(c);  
					break;

				case ")":  //Pop and append operators from the stack until an open parenthesis is encountered
					while ( !stack.isEmpty() && !stack.peek().equals("(") ) {
						result.append(stack.pop()).append(" ");
					}
					stack.pop();   // Pop the open parenthesis from the stack
					break;

				default:  //Handle operators based on their precedence
					while ( !stack.isEmpty() && precedence(stack.peek().charAt(0)) >= precedence(c.charAt(0)) ) {
						result.append(stack.pop()).append(" ");
					}
					stack.push(c);
					break;
				}
			}
		}
		// Pop and append any remaining operators from the stack to the result
		while ( !stack.isEmpty() ) {
			result.append(stack.pop()).append(" ");
		}

		return result.toString();
	}


	//determines the precedence of a mathematical operator  
	private static int precedence(char c) {
		switch ( c ) {
		case '+':
		case '-':
			return 1;
		case '*':
		case '/':
			return 2;
		case '^':
			return 3;
		default:
			return 0;
		}
	}

	private static boolean isOperator(String s) {
		if ( s.length() != 1 ) {
			return false;
		}
		switch ( s.charAt(0) ) {
		case '+':
		case '-':
		case '*':
		case '/':
		case '^':
			return true;
		default:
			return false;
		}
	}

	//to evaluate the result of a mathematical operation between two floating point numbers
	private static float evaluateOperator(float x , float y , char operator) {
		switch ( operator ) {
		case '+':
			return x + y;
		case '-':
			return x - y;
		case '*':
			return x * y;
		case '/':
			return x / y;
		case '^':
			return (float) Math.pow(x , y);
		}
		return 0;
	}

	//designed to evaluate a mathematical expression 
	public static float evaluate(String s) {
		CursorStack<Float> stack = new CursorStack<>();
		String[] tokens = s.split(" ");
		for ( String token : tokens ) {
			if ( isOperator(token) ) {
				float y = stack.pop();
				float x = stack.pop();
				float result = evaluateOperator(x , y , token.charAt(0));
				stack.push(result);
			} else {
				stack.push(Float.parseFloat(token));
			}
		}
		return stack.pop();
	}


	public static String postfixToPrefix_(String postfex) {
		CursorStack<String> opStack = new CursorStack<>();
		String[] data = postfex.split(" ");
		String output = "";

		int i;
		for ( i = data.length - 1 ; i >= 0 ; i-- ) {
			if ( isOperator(data[i]) ) {  //If the element is an operator, push it onto the stack
				opStack.push(data[i]);
			} else {
				output += 4 + " ";
				i--;
				break;
			}
		}

		for ( ; i >= 0 ; i-- ) {
			output = data[i] + " " + output;
			output = opStack.pop() + " " + output;
		}
		return output.trim();  // Return the resulting prefix expression, removing extra spaces
	}

	public static String postfixToPrefix(String postfix) {
		CursorStack<String> stack = new CursorStack<>();
		String[] data = postfix.split(" ");
		for ( String item : data ) {
			try {
				Double.parseDouble(item);  // If the item is a number, push it onto the stack
				stack.push(item);
			} catch ( NumberFormatException e ) {

				if ( isOperator(item) ) { // If the item is an operator, pop two operands from the stack and create a prefix expression
					String operand2 = stack.pop();
					String operand1 = stack.pop();
					String prefixExpression = item + " " + operand1 + " " + operand2;
					stack.push(prefixExpression);
				}
			}
		}
		return stack.pop();
	}

	private static boolean isOperand(char c) {
		return Character.isLetterOrDigit(c);
	}

}
 