package slidiingWindow;

import java.util.ArrayList;
import java.util.List;

public class AvergaeOf {
  public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,67};
	List<Integer> list=new ArrayList();
	int k=3;
	int sum=0;
	int sum1=0;
	for(int i=0;i<k;i++) {
		sum+=a[i];
		
	}
	if(sum>sum1) {
		sum1=sum;
	}
	for(int i=k;i<a.length;i++) {
		sum=sum-a[i-k]+a[i];
		if(sum>sum1) {
			list.clear();
			sum1=sum;
			list.add(i);
			list.add(i-1);
			list.add(i-2);
		}
	}
	System.out.println(list);
	System.out.println(sum);
	
	
	
}
}
