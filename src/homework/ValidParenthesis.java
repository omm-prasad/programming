package homework;

import java.util.Stack;

public class ValidParenthesis {
  public static void main(String[] args) {
	String s="{[(})]";
	Stack<Character> st=new Stack<>();
	char ch[]=s.toCharArray();
	for(int i=0;i<ch.length;i++) {
		if(ch[i]=='('||ch[i]=='{'||ch[i]=='[') {
			st.push(ch[i]);
		}else {
			if(st.isEmpty()) {
				System.out.println("false");
				return;
			}
			char top=st.pop();
			if((ch[i]==')'&&top!='(') ||
					(ch[i]==')'&&top!='(') ||
					(ch[i]==')'&&top!='(') ) {
				System.out.println("false");
				return;
			}
		}
	}
	System.out.println(st.isEmpty());
}
}
