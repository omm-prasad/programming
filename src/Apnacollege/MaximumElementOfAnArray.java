package Apnacollege;

public class MaximumElementOfAnArray {
  public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,7,10,8,9};
	int value=maximumElement(a,0);
	System.out.println(value);
}
  public static int maximumElement(int[]a,int n) {
	  if(n==a.length-1) {
		  return a[n]; 
	  }
	  int compare=maximumElement(a,n+1);
	  if(compare<a[n]) {
		  return a[n];
	  }
	    return compare;
	  
  }
}
