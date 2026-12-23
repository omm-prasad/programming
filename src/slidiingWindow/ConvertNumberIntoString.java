package slidiingWindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConvertNumberIntoString {
   public static void main(String[] args) {
	   int a=2314;
	   Map<Integer,String> map=new HashMap();
	   map.put(0,"Zero");
	   map.put(1, "one");
	   map.put(2,"two");
	   map.put(3, "three");
	   map.put(4, "four");
	   map.put(5, "five");
	   map.put(6, "six");
	   map.put(7, "seven");
	   map.put(8,"eight");
	   map.put(9, "nine");
	   List<String> list=new ArrayList<String>();
	   list=convertNumberToString(a,map);
	   System.out.println(list);
}
   public static List<String> convertNumberToString(int a,Map<Integer,String> map){
	   List<String> list1=new ArrayList();
	   int rem=a%10;
	  
	   if(a<0 ||a==0) {
		   
		   return list1;
	   }
	   if(rem==0) {
		  // list1.clear();
		   return list1;
	   }
	   
	   String s=map.get(rem);
	      
	   list1=convertNumberToString(a=a/10,map);
	   list1.add(s);
	   return list1;
	   
   }
   
}
