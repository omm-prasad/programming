package SelfStudy;

import java.util.HashMap;
import java.util.Map;

public class A {
   public static void main(String[] args) {
	
	   String s="MCMXCIV";
	   romanToInt(s);
	   //1994
}
  
   public static void romanToInt(String s) {
       int sum=0;
       Map<Character,Integer> map=new HashMap();
       map.put('I',1);
       map.put('V',5); //mcmxciv
       map.put('X',10);
       map.put('L',50);
       map.put('C',100);
       map.put('D',500);
       map.put('M',1000);
       char ch[]=s.toCharArray();
       
       for(int i=0;i<ch.length;i++){
          if(map.containsKey(ch[i])) {
        	     if(i==0) {
        	    	   sum+=map.get(ch[i]);
        	    	   System.out.println(sum);
        	     }
        	     else if(map.get(ch[i])>map.get(ch[i-1])) {
        	    	    int minus=map.get(ch[i])-map.get(ch[i-1])*2;
        	    	    sum+=minus;
        	    	    System.out.println(sum);
        	     }
        	     else {
        	    	     sum+=map.get(ch[i]);
        	    	     System.out.println(sum);
        	     }
          }
          
      }
       System.out.println(sum);
   
   }
	
}
