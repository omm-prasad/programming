package backtracking;

public class FindTheFirstOccurence {
   public static void main(String[] args) {
	 int a[]= {5,3,7,3,9};
	 int target=2;
	 int n=firstOccurence(a,target,0);
	 System.out.println(n);
}
   public static int firstOccurence(int a[],int target,int n) {
	   if(n==a.length-1) {
		   if(a[n]==target) {
			   return n;
		   }
		   return -1;
	   }
	   if(a[n]==target) {
		   return n;
	   }
	   return firstOccurence(a,target,n+1);
	  
   }
}
