package homework;

public class NextGreaterElement {
  public static void main(String[] args) {
	int a[]= {2,3,4,3,21,4,5,6,7,17};
	int max1=Integer.MIN_VALUE;
	int max2=Integer.MIN_VALUE;
	for(int i=0;i<a.length;i++) {
		if(a[i]>max1) {
			max1=a[i];
		}else if(a[i]>max2&& a[i]<max1) {
			max2=a[i];
		}
	}
	System.out.println(max2);
}
}
