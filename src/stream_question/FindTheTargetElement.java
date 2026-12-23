package stream_question;

import java.util.ArrayList;
import java.util.Collections;

public class FindTheTargetElement {
  public static void main(String[] args) {
	int a[]= {2,3,1,2,4,3,5,3,9,1};
	ArrayList<Integer> list=new ArrayList();
	ArrayList<Integer> list1=new ArrayList(Collections.nCopies(a.length, 0));
	int key=10;
	int index=0;
	int lastIndex=0;
	
	for(int i=0;i<a.length;i++) {
	 int sum=0;
	 for(int j=i;j<a.length;j++) {
		sum+=a[j];
		  if(sum==key) {
			index=i;
			lastIndex=j;
			for(int k=index;k<=lastIndex;k++) {
			  list.add(a[k]);
	       }
			break;
		}
	}
		//System.out.println(list);
		if(list.size()<list1.size() && list.size()>0 ) {
			list1.clear();
			list1.addAll(list);
//			System.out.println("------");
//			System.out.println(list1);
			list.clear();
		}
		list.clear();
		index=0;
		lastIndex=0;
	}
	System.out.println(list1);
 }
}
