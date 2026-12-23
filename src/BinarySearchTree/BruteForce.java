package BinarySearchTree;

public record BruteForce() {

	//maxSum subarray sum
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,-2,-3};
		int currSum=0;
		int maxSum=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			for(int j=i;j<a.length;j++) {
				for(int k=i;k<=j;k++) {
					currSum+=a[k];
				}
				if(maxSum<currSum) {
					maxSum=currSum;
				}
				currSum=0;
			}
		}
		System.out.println(maxSum);
	}
}
