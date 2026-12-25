package dailyPratice;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

//find duplicates using set
public class Q {
  public static void main(String[] args) {
	  int[] a = {10, 20, 30, 20, 40, 10, 50, 30};
	  Set<Integer> set=new HashSet<Integer>();
	  LinkedHashSet<Integer> set1=new LinkedHashSet<Integer>();
	  for(int i=0;i<a.length;i++) {
		  if(!set.add(a[i])) {
		       set1.add(a[i]);
		  }
	  }
	  System.out.println(set1);
	  
	 
	  
}
}
