package Group;

import java.util.ArrayList;

public class LongestconsecutiveArray {
  public static void main(String[] args) {
	  
	String s="pwwkew";
	StringBuffer sb=new StringBuffer();
	StringBuffer sb1=new StringBuffer();
	int count=0;
	
  for(int i=0;i<s.length();i++) {
	for(int j=i;j<s.length();j++) {
		
	  if((sb.indexOf(String.valueOf(s.charAt(j)))==-1)&&(count==0)){
			  sb.append(s.charAt(j));
			}
	  else {
		  break;
	  }
		}
	if(sb1.length()<sb.length()) {
		sb1.setLength(0);
		sb1.append(sb);
		sb.setLength(0);
	}
	count=0;
		
	}
  System.out.println(sb1);
  System.out.println(sb1.length());
	
}
}
