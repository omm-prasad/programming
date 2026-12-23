package Program;

import java.util.HashMap;
import java.util.Map;

public class Map1 {
   public static void main(String[] args) {
	int a[]= {1,2,3,4,5};
	int t=9;
	target(a,t);
	
}
   
   public static void target(int a[],int t) {
	   Map<Integer,Integer> map=new HashMap<>();
	   
	   for(int i=0;i<a.length;i++) {
		   int diff=t-a[i];
		   if(map.containsKey(diff)) {
			   System.out.println("found the key"+" "+diff+" "+a[i]);
			   return;
		   }
		   map.put(a[i],i);
	   }
	   System.out.println("not found in any two no sum is equal to my target");
   }
}
