package Apnacollege;

public class Maximum {
  public static void main(String[] args) {
	int a[]= {10,30,45,20};
	int res=findMaximum(a,0);
	System.out.println(res);
}
  public static int findMaximum(int a[],int n) {
	  int max=0;
	  if(n==a.length-1) {
		  max=a[n];
		  return max;
	  }
	  max=findMaximum(a,n+1);
	  if(max<a[n]) {
		  max=a[n];
		  return max;
	  }
	  return max;
  }
}
