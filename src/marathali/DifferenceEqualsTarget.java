package marathali;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DifferenceEqualsTarget {
   public static void main(String[] args) {
	int a[]= {1,2,21,45,67};
	List<Integer> list=new ArrayList<Integer>();
	int target=19;
	Arrays.sort(a);
	
	for(int i=0;i<a.length-1;i++) {
		int diff=0;
		for(int j=i+1;j<a.length;j++) {
			diff=a[j]-a[i];
			if(diff==target) {
				list.add(i);
				list.add(j);
				break;
			}
		}
	}
     System.out.println(list);
}
}
