package dailyPratice;

import java.util.Arrays;

//longest word in a string
public class O {
  public static void main(String[] args) {
	  String s = "Java is a powerful programming language";
	  String s1[]=s.split(" ");
//	  System.out.println(Arrays.toString(s1));
	  String s2="";
	  
	  for(int i=0;i<s1.length;i++) {
	     if(s1[i].length()>s2.length()) {
            	    s2=s1[i];
         }
	  }
	  System.out.println(s2);
}
}
