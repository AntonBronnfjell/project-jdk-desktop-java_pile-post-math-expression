import java.util.Stack;
import javax.swing.DefaultListModel;

public class classPost {

	private DefaultListModel<String> listProcessModel = new DefaultListModel<String>();
	
	public DefaultListModel<String> solveExpression(String Expression) {
		//Corrige gramatica matematica
		listProcessModel.addElement(Debug(Expression));
		//El que encuentra el postfijo
		listProcessModel.addElement(calculateExpressionInFix(Expression));
		//La cosa que resuelve el asunto 
		listProcessModel.addElement(calculateExpressionPostFix(calculateExpressionInFix(Expression)));
		return listProcessModel;
	}
	public String calculateExpressionInFix(String Expression) {
		Expression = Debug(Expression); 
	    String[] arrayInFix = Expression.split(" ");
	    classPile In = new classPile();
	    classPile Operators = new classPile();
	    Stack<String> Out = new Stack<String>();
	    
	    for (int i = arrayInFix.length - 1; i >= 0; i--) {
	    	In.Push(arrayInFix[i]);
	    }
	    
	    while (!In.isEmpty()) {
	        if (calculateExpressionPreFix(In.Peek()) == 1) {
	        	Operators.Push(In.Pop());
			} 
	        else if(calculateExpressionPreFix(In.Peek()) == 2) {
	        	while(!Operators.Peek().equals("(")) {
	        		Out.push(Operators.Pop());
	            }
	            Operators.Pop();
	            In.Pop();
	        }
	        else if(calculateExpressionPreFix(In.Peek()) == 3 || calculateExpressionPreFix(In.Peek()) == 4) {
	        	while(calculateExpressionPreFix(Operators.Peek()) >= calculateExpressionPreFix(In.Peek())) {
	        		Out.push(Operators.Pop());
		        }
		        	Operators.Push(In.Pop());
		        } 
		    else {
	            Out.push(In.Pop());
	        } 
    	} 
    	//String inFix = Expression.replace(" ", "");
     	//String postFix;
      	return Out.toString().replaceAll("[\\]\\[,]", "");
	}
	
	public String calculateExpressionPostFix(String Expression) {
		String Operator = "+-*/%"; 
		String[] postFix = Expression.split(" ");
	    classPile In = new classPile();
	    classPile Operators = new classPile();
	    for (int i = postFix.length - 1; i >= 0; i--) {
	    	In.Push(postFix[i]);
	    }
	    
	    while (!In.isEmpty()) {
	    	if (Operator.contains(In.Peek())) {
	    		Operators.Push(Evaluate(In.Pop(), Operators.Pop(), Operators.Pop()) + "");
	    	}
	    	else {
	    		Operators.Push(In.Pop());
	    	} 
	    }
	    //return String.format("Expression: {0}\nTotal: {1}", Expression, Operators.Peek());
	    return Operators.Peek();
	}
	
	public static int calculateExpressionPreFix(String Expression) {
		int preFix = 6;
		if (Expression.equals("^")) {
			preFix = 5;
		}
		else if (Expression.equals("*") || Expression.equals("/")) {
			preFix = 4;
		}
		else if (Expression.equals("+") || Expression.equals("-")) {
			preFix = 3;
		}
		else if (Expression.equals(")")) {
			preFix = 2;
		}
		else if (Expression.equals("(")) {
			preFix = 1;
		}
		return preFix;
	}
	
	public static double Evaluate(String Operator, String previousNumber, String nextNumber) {
	    double nextNumberInt = Double.parseDouble(nextNumber), previousNumberInt = Double.parseDouble(previousNumber);
	    if (Operator.equals("+")) {
	    	return (nextNumberInt + previousNumberInt);
	    }
	    else if (Operator.equals("-")) {
	    	return (nextNumberInt - previousNumberInt);
	    }
	    else if (Operator.equals("*")) {
	    	return (nextNumberInt * previousNumberInt);
	    }
	    else if (Operator.equals("/")) {
	        return (nextNumberInt / previousNumberInt);
	    }
	    else if (Operator.equals("%")) {
	    	return (nextNumberInt % previousNumberInt);
	    }
	    else {
	        return 0;
	    }
	}
	
	public static String Debug(String Expression) {
	    Expression = "(" + Expression.replaceAll("\\s+", "") + ")";
	    String Symbols = "+-*/()";
	    String newExpression = "";
	  
	    for (int i = 0; i < Expression.length(); i++) {
	    	if (Symbols.contains("" + Expression.charAt(i))) {
	    		newExpression += " " + Expression.charAt(i) + " ";
	    	}
	    	else {
	    		newExpression += Expression.charAt(i);
	    	}
	    }
	    return newExpression.replaceAll("\\s+", " ").trim();
	} 
}
