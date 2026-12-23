package Group;

import java.util.ArrayList;
import java.util.Arrays;

public class ReArrangePositiveAndNegativeNumbers {
  public static void main(String[] args) {
	int a[]= {1,2,-3,4,-8,9,-7};
	int res[]=new int[a.length];
	int k=0;
	int j=a.length-1;
	
	ArrayList<Integer> even=new ArrayList(); int l=0;
	ArrayList<Integer> odd=new ArrayList(); int m=0;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]>=0) {
			even.add(a[i]);
		}else {
			odd.add(a[i]);
		}
	}
	for(int i=0;i<res.length;i++) {
		if(i%2==0) {
			res[i]=(even.get(l));
			l++;
		}
		else {
			res[i]=odd.get(m);
			m++;
		}
	}
	
	System.out.println(Arrays.toString(res));
	
	
	
	 
  }
}
