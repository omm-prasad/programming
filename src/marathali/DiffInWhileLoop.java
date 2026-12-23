package marathali;

import java.util.ArrayList;
import java.util.List;

public class DiffInWhileLoop {
  public static void main(String[] args) {
	int a[]= {1,2,21,45,67};
	int target=24;
	List<Integer> list=new ArrayList<Integer>();
	
	int i=0;
	int j=a.length-1;
	int mid=i+j/2;
	while(i<j) {
		int diff=a[j]-a[i];
		
		if(diff==target) {
			list.add(i);
			list.add(j);
			break;
		}
	else if(diff>target) {
			j--;
		}else {	
			i++;
	}
		
	}
	System.out.println(list);
}
}
