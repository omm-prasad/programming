package dailyPratice;

import java.util.Arrays;

public class MissingNumber {
  
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7,9};
		
		int n=a[a.length-1];
		int sum=0;
		int actualSum= n*(n+1)/2;
         
	    for(int i=0;i<a.length;i++) {
	    	  sum+=a[i];
	    }
	    int missing=actualSum-sum;
	    System.out.println(missing);
	}
}
