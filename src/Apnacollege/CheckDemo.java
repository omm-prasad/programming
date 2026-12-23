package Apnacollege;

import java.util.ArrayList;
import java.util.List;

public class CheckDemo {
  public static void main(String[] args) {
	String s="abcde";
	List<String> list=new ArrayList();
	for(int i=0;i<s.length();i++) {
		list.add(""+s.charAt(i));
	  for(int j=0;j<s.length();j++) {
	     if(s.charAt(i)==s.charAt(j)) {
				continue;
			}
			list.add(""+s.charAt(i)+""+s.charAt(j));
		}
	}
	list.add(s);
	System.out.println(list);
  }
}
