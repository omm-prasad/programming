package Program;

public class FibonecisSeries {
public static void main(String[] args) {
	
	System.out.println(fibonecis(5));
}
public static int fibonecis(int n) {
	if(n==0||n==1) {
		return 1;
	}
	int fn=fibonecis(n-1);
	int fm=fibonecis(n-2);
	int fs=fm+fn;
	return fs;
}
}
