package dailyPratice;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElementsAnArray {
  public static void main(String[] args) {
	int a[]= {1,2,3,4,3,2,1,2,3,4,5,90,6,7,8,9};
	Set<Integer> set=new HashSet<Integer>();
	Set<Integer> duplicate=new HashSet<Integer>();
	
	for(int i=0;i<a.length;i++) {
		if(!set.add(a[i])) {	
			duplicate.add(a[i]);
		}
	}
	System.out.println(duplicate);
	
			
}
}
