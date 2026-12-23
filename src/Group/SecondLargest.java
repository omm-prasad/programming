package Group;

import java.util.Arrays;

public class SecondLargest {
  
	public static void main(String[] args) {
	    String s="HeLoL";
	    System.out.println(s);
		String s1="";
		char ch[]=s.toCharArray();
				
		for(int i=0;i<ch.length;i++) {
			
			if(ch[i]>=97 && ch[i]<=122) {
				int ch1=ch[i]-32;
				char ch2=(char)ch1;
				
				s1+=ch2;
				
			}
		}
		System.out.println(s1);
	}
}
