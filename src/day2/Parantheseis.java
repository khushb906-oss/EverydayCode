package day2;

import java.util.Stack;

public class Parantheseis {
	public static void main(String[] args) {
		String s="()[]{}";
		//String s="([)]";
	boolean ans=checking(s);
	System.out.println(ans);
	}

	private static boolean checking(String s) {
		Stack<Character> stack=new Stack<>();
		
		for(char ch:s.toCharArray()) {
			if(ch=='(') {
				stack.push(')');
			}else if(ch=='{') {
				stack.push('}');
			}else if(ch=='[') {
				stack.push(']');
			}else {
				if(stack.empty()||stack.pop()!=ch) {
					return false;
				}
			}
		}
		
		return stack.isEmpty();
	}

}
