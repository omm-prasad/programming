package Group;

public class MaxSumContiguousSubArray {
   public static void main(String[] args) {
	 int a[]= {2,1,3,4,-1,2,1,-5,4};
	 
	 int st=0;
	 int tSum=0;
	 int end=a.length-1;
	 int maxsum=0;
	 int sum=0;
	 int leftSum=0;
	 int rightSum=0;
	 int total=0;
	 
	 int left[]=new int[a.length/2];
	 int right[]=new int[a.length-left.length];
	 
	 for(int i=0;i<left.length;i++) {
		 leftSum+=left[i];
	 }
	 for(int i=0;i<right.length;i++) {
		 rightSum+=right[i];
	 }
	 
	 for(int i=0;i<a.length;i++) {
		 maxsum+=a[i];
	 }
	 while(st<=end) {
		 for(int i=st;i<=end;i++) {
			 
			tSum+=a[i];
			
		 }
		 if(total<tSum) {
				total=tSum;
			}
		 tSum=0;
		 st++;
		 end--;
	 }
	 
	 while(true) {
		 if(leftSum<rightSum) {
			 if(rightSum<maxsum) {
				 if(maxsum>total) {
					 System.out.println("maximum sum is maxSum:"+maxsum);
					 break;
				 }
				 else {
					 System.out.println("maximum sum is total:"+total);
					 break;
				 }
			 }
			 else {
				 if(rightSum>total) {
					 System.out.println("maximum sum is rightsum:"+rightSum);
					 break;
				 }
				 else {
					 System.out.println("maximum sum is total:"+total);
					 break;
				 }
			 }
		 }else {
			 if(leftSum<maxsum) {
				 if(maxsum>total) {
					 System.out.println("maximum sum is maxsum:"+maxsum);
					 break;
				 }
				 else {
					 System.out.println("maximum sum is total:"+total);
					 break;
				 }
			 }
			 else {
				 if(leftSum>total) {
					 System.out.println("maximum sum is leftsum:"+leftSum);
					 break;
				 }
				 else {
					 System.out.println("maximum sum is total:"+total);
					 break;
				 }
			 }
		 }
	 }
	 
	 
}
}
