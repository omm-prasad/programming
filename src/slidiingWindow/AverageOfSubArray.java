package slidiingWindow;

import java.util.ArrayList;

public class AverageOfSubArray {
  public static void main(String[] args) {
	int a[]= {1,3,2,6,-1,4,1,8,2};
	int k=5;
	float res=11/2;
	System.out.println("check"+res);
	ArrayList<Double> list = new ArrayList();
	int windowAvg=0;
	for(int i=0;i<k;i++) {
		windowAvg+=a[i];
	}
	
	double avg=(double)windowAvg/k;
	list.add(avg);
	avg=0.0;
	for(int i=k;i<a.length;i++) {
		windowAvg=windowAvg-a[i-k]+a[i];
		avg=(double)windowAvg/k;
		list.add(avg);
	    avg=0.0;
	}
	System.out.println(list);
}
}
