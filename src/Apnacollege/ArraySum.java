package Apnacollege;

public class ArraySum {
  public static void main(String[] args) {
	int a[]= {1,2,3,4};
	int res=arrayOfSum(a,0);
	System.out.println(res);
}
  public static int arrayOfSum(int a[],int n) {
	  int sum=0;
	  if(n==a.length-1) {
		  sum=sum+a[n];
		  return sum;
	  }
	  sum=arrayOfSum(a,n+1);
	  sum=sum+a[n];
	  return sum;
  }
}
