package slidiingWindow;

public class TowerOfHanoi {
 public static void main(String[] args) {
	
	int a[]= {4,2,1};
	 int b[]=new int[a.length];
	 b=towerOfHanoi(a,0);
	 
	
}
 public static int[] towerOfHanoi(int a[],int n) { 
	 int b[]=new int[a.length];
	 if(n==a.length-1) {
		
	 }
	 towerOfHanoi(a,n+1);
	 
 }
}
