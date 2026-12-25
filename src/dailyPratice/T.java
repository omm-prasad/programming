package dailyPratice;

import java.util.LinkedHashSet;

//find common elements
public class T {
  public static void main(String[] args) {
	  int[] a = {10, 20, 30, 40, 50};
	  int[] b = {20, 40, 60, 80};
	  
	  LinkedHashSet<Integer> set=new LinkedHashSet<Integer>();
	  LinkedHashSet<Integer> duplicate=new LinkedHashSet<>();
	  
	  for(int i=0;i<a.length;i++) {
		  set.add(a[i]);
	  }
	  for(int i=0;i<b.length;i++) {
		  if(!set.add(b[i])) {
			  duplicate.add(b[i]);
		  }
	  }
	  System.out.println(duplicate);
}
}
