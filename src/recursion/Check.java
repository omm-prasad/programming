package recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Check {
  public static void main(String[] args) {
	int a[]= {1,2,3};
	Set<Set<Integer>> set=new HashSet<Set<Integer>>();
	for(int i=0;i<a.length;i++) {
		
		for(int j=0;j<a.length;j++) {
			Set<Integer> set1=new HashSet();
			set1.add(a[i]);
			set1.add(a[j]);
			set.add(set1);
		}
	}
	
	System.out.println(set);
}
}
