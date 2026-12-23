package Group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FindOneMissingNumber {
  public static void main(String[] args) {
	Map<Integer,Integer> map=new HashMap();
	int a[]= {1,2,3,4,5,7,8,9,5,4};
	int max=0;
	
	for(int i=0;i<a.length;i++) {
		if(max<a[i]) {
			max=a[i];
		}
	}
	int k=0;
	int sum=0;
	
	ArrayList<Integer> list=new ArrayList();
	int total=max*(max+1)/2;
	
	
	 for(int i=0;i<a.length;i++) {
		 if(map.containsKey(a[i])) {
			 list.add(a[i]);
		 }
		 else {
			 sum+=a[i];
			 map.put(k, a[i]);
			 k++;
		 }
	 }
	 int missing=total-sum;
	 System.out.println("missing Number is :"+missing);
	 System.out.print("duplicate number is:");
	 System.out.print(list);
	
	
}
}
