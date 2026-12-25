package dailyPratice;

public class MaximumSubArray {
  public static void main(String[] args) {
	  int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
	  int currSum=a[0];
	  int maxSum=a[0];
	  
	  for(int i=1;i<a.length;i++) {
		  
		  currSum=Math.max(a[i], a[i]+currSum);
		  maxSum=Math.max(maxSum, currSum);
	  }
	  System.out.println(maxSum);
}
}
