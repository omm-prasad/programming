package slidiingWindow;

import java.util.ArrayList;
import java.util.List;

public class MaximumSumSubarray {
	public static void main(String[] args) {
		int[] arr = {2, 1, 5, 1, 3, 2};
		int k = 3;
		List<Integer> list=new ArrayList<Integer>();
		int sum=0;
		for(int i=0;i<k;i++) {
			list.add(i);
			
			sum=sum+arr[i];
		}
		int maxSum=sum;
		sum=0;
		int maxSum1=0;
		if(maxSum>maxSum1) {
			maxSum1=maxSum;
		}
		for(int i=k;i<arr.length;i++) {
			sum=maxSum-arr[i-k]+arr[i];
			maxSum=sum;
			if(maxSum>maxSum1) {
				list.clear();
				list.add(i-2);
				list.add(i-1);
				list.add(i);
				maxSum1=maxSum;
			}
			sum=0;
		}
		System.out.println(list);
		System.out.println(maxSum1);
	}
	
}
