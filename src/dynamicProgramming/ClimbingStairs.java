package dynamicProgramming;

public class ClimbingStairs {
	
	public static int hii(int n,int dp[]) {
		
		for(int i=1;i<=n;i++) {
			if(i==1) {
				dp[i]=dp[i-1]+0;
			}
			else {
				dp[i]=dp[i-1]+dp[i-2];
			}
		}
		return dp[n];
	}
  public static void main(String[] args) {
	int n=5;
	int dp[]=new int[n+1];
	dp[0]=1;
	System.out.println(hii(n,dp));;
}
} 
