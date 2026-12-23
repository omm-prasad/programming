package Apnacollege;

public class ArrayIsSorted {
    public static void main(String[] args) {
		int a[]= {2,3,4,9,34,2,13,90};
		boolean b=isSorted(a,0);
		System.out.println(b);
	}
    public static boolean isSorted(int []a,int n) {
       if(n==a.length-1) {
    	     return true;
       }
       if(a[n]>a[n+1]) {
    	     return false;
       }
        return isSorted(a,n+1);
       
    	    
    	    
    }
}
