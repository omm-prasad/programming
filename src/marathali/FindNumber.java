package marathali;

import java.util.Arrays;
import java.util.HashMap;

public class FindNumber {
  public static void main(String[] args) {
	int target=5;
	int nums[]= {1,2,4,3,6,7};
	int[]res=find(nums,target);
	System.out.println(Arrays.toString(res));
}
  public static int[] find(int []nums,int target) {
	  
	  int st=0;
	  int end=nums.length-1;
	  while(st<end) {
		  int sum=nums[st]+nums[end];
		  if(sum==target) {
			  return new int[] {st,end};
		  }
		  else if(sum>target) {
			  end--;
		  }else {
			  st++;
		  }
	  }
	  return new int[0];
  }
}
