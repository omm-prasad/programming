package Apnacollege;

import java.util.ArrayList;
import java.util.List;

public class GenerateAllSubsequence {
   public static void main(String[] args) {
	  List<String> list=new ArrayList<String>();
	  String s="abcde";//abcde,ab,ac,ad,ae,bc,bd,be,cd,ce,de,a,b,c,d,e
	 list= allSubsequence(s,0);
	 System.out.println(list);
}
   public static List<String> allSubsequence(String s,int n){
	   List<String> list=new ArrayList();
	   if(n==s.length()-1) {
		   list.add(s);
		   list.add(""+s.charAt(n));
		   list.add(""+s.charAt(n)+""+s.charAt(s.length()-s.length()));
		   return list;
	   }
	   list=allSubsequence(s,n+1);
	   list.add(""+s.charAt(n));
	   list.add(""+s.charAt(n)+""+s.charAt(n+1));
	   return list;
	   
		   
	   
   }
   
}
