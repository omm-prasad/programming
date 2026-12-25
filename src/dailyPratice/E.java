package dailyPratice;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

//duplicate
public class E {
 public static void main(String[] args) {
	 int[] a = {10, 20, 30, 20, 40, 10, 50};
	 Set<Integer> set=new HashSet<Integer>();
	 LinkedHashSet<Integer> set2=new LinkedHashSet<Integer>();
	 
	 for(int i=0;i<a.length;i++) {
		 if(!set.add(a[i])) {
			 set2.add(a[i]);
		 }
	 }
	 System.out.println(set2);
}
}
