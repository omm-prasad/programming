package homework;

public class FindtheDuplicate {
public static void main(String[] args) {
	int a[]= {1,2,1,6,5,4,5,6,7,8};
	int b[]=new int[10];
	for(int i=0;i<a.length;i++) {
		b[a[i]]++;
	}
	for(int i=0;i<b.length;i++) {
		if(b[i]>1) {
		System.out.println(i+"=>"+b[i]);
		}
	}
}
}
