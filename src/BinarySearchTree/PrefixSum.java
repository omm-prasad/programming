package BinarySearchTree;

public class PrefixSum {
  public static void main(String[] args) {
	int a[]= {1,2,3,4,-2,-2,-4};
	int max=Integer.MIN_VALUE;
	int curr=0;
	int prefixSum[]=new int[a.length];
	for(int i=0;i<a.length;i++) {
		prefixSum[i] = i==0?a[i]:prefixSum[i-1]+a[i];
		
	}
	for(int i=0;i<a.length;i++) {
		
		for(int j=i;j<a.length;j++) {
			curr = i==0?prefixSum[j]:prefixSum[j]-prefixSum[i-1];
			if(max<curr) {
				max=curr;
			}
		}
		
		
	}
	System.out.println(max);
}
}
