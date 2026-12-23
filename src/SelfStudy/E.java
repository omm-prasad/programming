package SelfStudy;

public class E {
	public static int m1(int n) {
		if(n==0) {
			return 0;
		}
		int res=m1(n-1);
		return res;
	}
 public static void main(String[] args) {
	int n=3;
	System.out.println(m1(n));
}
}
