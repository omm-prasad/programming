package SelfStudy;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParenthesis {
   public static void main(String[] args) {
	String s="(){}";
	 System.out.println(isvalid(s));
   }
	public static boolean isvalid(String s) {
	Deque<Character> stack=new ArrayDeque();
	
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch=='('||ch=='{'||ch=='[') {
			stack.push(ch);
		}
		else {
			if(stack.isEmpty()) {
				return false;
			}
			char top=stack.pop();
			if((ch==')' &&top!='(')||
				(ch=='}' && top!='{')||
				(ch==']' && top!='[')) {
				return false;
			}
		}
	}
	return true;
	
}
}
