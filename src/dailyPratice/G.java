package dailyPratice;
//maximum subarraySum kadens algorithm
public class G {
  public static void main(String[] args) {
	  int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
	  int currSum=0;
	  int maxSum=0;
	  
	  for(int i=0;i<a.length;i++) {
		  
		  currSum=Math.max(a[i], currSum+a[i]);
		  maxSum=Math.max(maxSum, currSum);
	  }
	  System.out.println(maxSum);
}
}
