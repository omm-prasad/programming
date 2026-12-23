package Group;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CheckIsGreater {
  public static void main(String[] args) {
	int a[]= {-3,5,1,-4,-5};
	List<Integer>list=check(a);
	Collections.reverse(list);
	System.out.println(list);
			}
	public static List check(int a[]) {
		ArrayList<Integer>list=new ArrayList();
		int j=a.length-1;
		int st=0;
		int max=0;
		while(st<=j) {
			if(j==a.length-1) {
				max=a[j];
				list.add(max);
			}
			else if(max<a[j]) {
				max=a[j];
				list.add(max);
			}
			j--;
		}
		return list ;
		
	} 
	
}
