package dailyPratice;

public class LargestElement {
  public static void main(String[] args) {
	int []a= {10, 25, 5, 40, 15};
	int ele=Integer.MIN_VALUE;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]>ele) {
			ele=a[i];
		}
	}
	System.out.println(ele);
}
}
