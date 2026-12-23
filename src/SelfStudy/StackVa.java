package SelfStudy;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackVa {
  public static void main(String[] args) {
	String s="({}[]";
	System.out.println(isvalid(s));
	
}
  public static boolean isvalid(String s) {
	  Deque<Character> stack=new ArrayDeque();
	 for(int i=0;i<s.length();i++) {
		 char ch=s.charAt(i);
		 stack.push(ch);
		 if(stack.isEmpty()) {
		 }
			 char ch1=stack.pop();
			 if(ch==')'&& ch1!='(') {
				 return false;
			 }
			 
		 }
		 stack.clear();
		 
	 }
	 return true;
  }
}
