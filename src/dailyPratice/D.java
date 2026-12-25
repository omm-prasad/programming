package dailyPratice;
//missing number
public class D {
  public static void main(String[] args) {
	  int[] a = {1, 2, 4, 5, 6};
	  int n=a[a.length-1];
	  int totalSum=n*(n+1)/2;
	  int sum=0;
	  for(int i=0;i<a.length;i++) {
		  sum+=a[i];
	  }
	  int missing=totalSum-sum;
	  System.out.println(missing);
	  
}
}
