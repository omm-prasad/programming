package SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;

public class ContainerWithMostWater {
  public static void main(String[] args) {
	int a[]= {1,8,6,2,5,4,8,3,7};
	ArrayList<Integer> list=new ArrayList();
	int leftmax=0;
	int rightMax=0;
	int res=0;
	for(int i=0;i<a.length-1;i++) {
		if(i==0 ) {
			continue;
		}else {
			 leftmax=a[i-1];
			  rightMax=a[i+1];
			  int water= Math.min(rightMax, leftmax);
			  if(res<water) {
				  res=water;
				  list.clear();
				  list.add(i-1);
				  list.add(i+1);
			  }
		}
	}
	System.out.println("container with most water is"+res*res);
	System.out.println("in between this length"+list);
}
}
