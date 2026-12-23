package Group;

import java.util.ArrayList;
import java.util.Arrays;

public class ReverseWord {
	public static void main(String[] args) {
      String s="java is easy";
      String []s1=s.split(" ");
      String res="";
      ArrayList<String> list=new ArrayList();
      System.out.println(Arrays.toString(s1));
      
      for(int i=0;i<s1.length;i++) {
    	     for(int j=s1[i].length()-1;j>=0;j--) {
    	    	    res=res+s1[i].charAt(j);
    	     }
    	     list.add(res);
    	     res="";
      }
      System.out.println(list);
	}
}
