package slidiingWindow;

import java.util.ArrayList;
import java.util.List;

public class FirstNegativeNumber {
  public static void main(String[] args) {
	int a[]= {12, -1, -7, 8, -15, 30, 16, 28};
	int k=3;
	List<Integer> list=new ArrayList();
	List<Integer> list1=new ArrayList();
	int count=0;
	for(int i=0;i<k;i++) {
		list.add(a[i]);
		if(list.get(i)<0) {
			count++;
			if(count==1)
			  list1.add(i);
		}
	}
	for(int i=k;i<a.length;i++) {
		list.removeFirst();
		list.add(a[i]);
		if(list.get(i)<0) {
			list1.add(list.get(i));
		}else if(list.get(i-1)<-0) {
			list1.add
		}
		
	}
	
}
}
