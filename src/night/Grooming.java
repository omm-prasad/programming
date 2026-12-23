package night;

import java.util.Arrays;

public class Grooming {
  public static int climbingStairs(int n,int dp[]) {
	   if(n==0) {
		   return 1;
	   }
	   if(n<0) {
		   return 0;
	   }
	   if(dp[n]!=0) {
		   return dp[n];
	   }
	    dp[n]=climbingStairs(n-1,dp) + climbingStairs(n-2,dp)+climbingStairs(n-3,dp);
	    return dp[n];
  }
	public static void main(String[] args) {
		int n=5;
		int dp[]=new int[n+1];
		System.out.println(climbingStairs(n,dp));
		
	}
}

		