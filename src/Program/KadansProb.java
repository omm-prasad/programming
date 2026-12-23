package Program;

public class KadansProb {
	public static void main(String[] args) {
		int a[]= {2,3,4,5,6,7};
		 System.out.println( maxSum(a));

	}
	
	public static int maxSum(int a[]) {
		int currsum=a[0];
		int maxsum=a[0];
		for(int i=1;i<a.length;i++) {
			currsum=Math.max(maxsum, a[i]+currsum);
			maxsum=Math.max(maxsum,currsum);
		}
		return maxsum;
	}
	
}
