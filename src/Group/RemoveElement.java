package Group;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveElement {
 public static void main(String[] args) {
	int a[]= {1,2,2,3,1};
	
	System.out.println(remove(a));
 }
	public static int remove(int []a) {
		ArrayList<Integer> list=new ArrayList<>();
		if(a.length!=0) {
			for(int i=0;i<a.length;i++) {
			if(!list.contains(a[i])) {
				list.add(a[i]);
			}
		}
		}
		
		return list.size();
	}
}

