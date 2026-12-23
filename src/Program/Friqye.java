package Program;

import java.util.HashMap;
import java.util.Map;

public class Friqye {
 public static void main (String[]args){
	  String st="abcabd";
	  count(st);
 }
 public static void count(String s) {
	 char ch[]=s.toCharArray();
	 Map<Character,Integer> map=new HashMap();
	 
	 for(int i=0;i<ch.length;i++) {
		 if(map.get(ch[i])==null) {
			 map.put(ch[i],1);
		 }
		 else {
			 int c=map.get(ch[i]);
			 c++;
			 map.put(ch[i],c);
		 }
	 }
	 System.out.println(map);
	 }
}
