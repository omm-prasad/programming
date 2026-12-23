package SelfStudy;

public class Contiguous {
  public static void main(String[] args) {
	int a[]= {1,2,3,3,6,7,8,9};
	int key=6;
	int count=0;
	
	for(int i=0;i<a.length;i++) {
		int sum=0;
		for(int j=i;j<a.length;j++) {
			sum+=a[j];
			if(sum==key) {
				count++;
				break;
			}
		}
	}
	System.out.println(count);
}
}
