package dailyPratice;

import java.util.LinkedHashSet;
import java.util.Set;

//union , intersection
public class U {
  public static void main(String[] args) {
	  int[] a = {10, 20, 30, 40};
	  int[] b = {30, 40, 50, 60};
	  
	  LinkedHashSet<Integer> set=new LinkedHashSet<Integer>();
	  LinkedHashSet<Integer> common=new LinkedHashSet<Integer>();
	  
	  for(int i=0;i<a.length;i++) {
		  set.add(a[i]);
	  }
	  for(int i=0;i<b.length;i++) {
		  
		  if(!set.add(b[i])) {
			  common.add(b[i]);
		  }
	  }
	  System.out.println(set);
	  System.out.println(common);
}
}
