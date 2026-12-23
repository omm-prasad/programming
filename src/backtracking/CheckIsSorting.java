package backtracking;

public class CheckIsSorting {
  public static void main(String[] args) {
	int a[]= {1,2,3,45};
	boolean b=isSorting(a,0);
	System.out.println(b);
}
  public static boolean isSorting(int a[],int n) {
	  
	  if(n==a.length-1) {
		  return true;
	  }
	  if(!(a[n]<a[n+1])) {
		  return false;
	  }
	  return isSorting(a,n+1);

	  
  }
}
