package slidiingWindow;

import java.util.ArrayList;

public class SumArray {
    public static void main(String[] args) {
		int a[]= {4,2,7,1,8};
		ArrayList<Integer> list=new ArrayList();
		int windowSum=0;
		int k=2;
		for(int i=0;i<k;i++) {
			windowSum+=a[i];
			
		}
		int maxSum=windowSum;
		for(int i=k;i<a.length;i++) {
			
			windowSum=windowSum-a[i-k]+a[i];
		    if(maxSum<windowSum) {
		    	    maxSum=windowSum;
		    	    list.add(i-1);
		    	    list.add(i);
		    }
		    
		}
		System.out.println(maxSum);
		System.out.println("index is"+list);
	}
}
