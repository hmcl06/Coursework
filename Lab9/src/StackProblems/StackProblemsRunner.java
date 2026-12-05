package StackProblems;

import java.util.Stack;

//Student Name: Heath McLaughlin
//LSU ID: 896284248
//Assignment: Lab 9

public class StackProblemsRunner {
    public static void main(String[] args) {
		testPalindrome();

		testBalanced();

		testExpression();
    }

	public static void testPalindrome(){
		String[] testCases = {"racecar", "ABBA", "DeTarTrAtEd", "Taco cat", "A man, a plan, a canal, Panama!", "", "a", "steve", "aaaaba", "abc"};
		boolean[] expectedResults = {true, true, true, true, true, true, true, false, false, false};
		String failedCases = "";
		int numFails = 0;

		for(int i = 0; i < testCases.length; i++){
			boolean result = isPalindrome(testCases[i]);
			if(result != expectedResults[i]){
				numFails++;
				failedCases += "\t-> " + testCases[i] + "\n\t\tExpected :: " + expectedResults[i] + "\n\t\tGot :: "+ result + "\n";
			}
		}

		System.out.printf("Passed %d cases. Failed %d cases.%nFailed Cases:%n%s", testCases.length - numFails, numFails, failedCases);
	}

	public static void testBalanced(){
		String[] testCases = {"({[(([{()}]))]})", "[]{}({}{}[]){}[]", "{}{}({()})", "", "()", "{", "((){}{}", "}", "[([{}]))", "[]{}({{}}[}]){}[]"};
		boolean[] expectedResults = {true, true, true, true, true, false, false, false, false, false};
		String failedCases = "";
		int numFails = 0;

		for(int i = 0; i < testCases.length; i++){
			boolean result = isBalancedExpression(testCases[i]);
			if(result != expectedResults[i]){
				numFails++;
				failedCases += "\t-> " + testCases[i] + "\n\t\tExpected :: " + expectedResults[i] + "\n\t\tGot :: "+ result +"\n";
			}
		}

		System.out.printf("Passed %d cases. Failed %d cases.%nFailed Cases:%n%s", testCases.length - numFails, numFails, failedCases);
	}

	public static void testExpression(){
		String[] testCases = {"42+351-*+", "545*+5/", "222^^", "54^52^/5/", "99*7+8/56-*56++"};
		int[] expectedResults = {18, 5, 16, 5, 0};
		String failedCases = "";
		int numFails = 0;

		for(int i = 0; i < testCases.length; i++){
			int result = evaluateExpression(testCases[i]);
			if(result != expectedResults[i]){
				numFails++;
				failedCases += "\t-> " + testCases[i] + "\n\t\tExpected :: " + expectedResults[i] + "\n\t\tGot :: "+ result +"\n";
			}
		}

		System.out.printf("Passed %d cases. Failed %d cases.%nFailed Cases:%n%s", testCases.length - numFails, numFails, failedCases);
	}

    public static boolean isPalindrome(String s)
    {
    	char[] chars = s.replaceAll("[^a-zA-Z0-9]","").toCharArray();
        Stack<Character> palindrome = new Stack<>();
        
        for(int i = 0; i < chars.length; i++) {
        	palindrome.push(chars[i]);
        }
        String reverse = "";
        
        for(int i = 0; i < chars.length; i++) {
        	reverse += palindrome.pop();
        }
        
        if(s.replaceAll("[^a-zA-Z0-9]","").equalsIgnoreCase(reverse)) {
        	return true;
        }

		return false;
    }

    public static boolean isBalancedExpression(String s)
    {
    	char[] chars = s.toCharArray();
        Stack<Character> exp = new Stack<>();

        for(int i = 0; i < chars.length; i++) {
        	if(chars[i] == '(' || chars[i] == '{' || chars[i] == '[') {
        		exp.push(chars[i]);
        	} else if(chars[i] == ')' || chars[i] == '}' || chars[i] == ']') {
        		if(exp.empty()) {
        			return false;
        		}
        		char op = exp.pop();
        		if((op == '(' && chars[i] != ')') || (op == '{' && chars[i] != '}') || (op == '[' && chars[i] != ']')) {
        			return false;
        		}
        	}
        }

		return exp.isEmpty();
    }

    public static int evaluateExpression(String s)
    {
    	char[] chars = s.toCharArray();
        Stack<Integer> exp = new Stack<>();	
        
        for(char c : chars) {
        	if(Character.isDigit(c)) {
        		exp.push(c - '0');
        	} else {
        		int b = exp.pop();
        		int a = exp.pop();
        		
        		switch (c) {
        		case '+': exp.push(a + b); 
        		break;
        		case '-': exp.push(a - b);
        		break;
        		case '*': exp.push(a * b);
        		break;
        		case '/': exp.push(a / b);
        		break;
        		case '^': exp.push((int) Math.pow(a, b));
        		break;
        		}
        	}
        }
        if(!exp.isEmpty()) {
        	return exp.pop();
        }

		return -1;
    }

}
