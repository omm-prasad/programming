package Program;

public class TilingProblem {
public static void main(String[] args) {
	System.out.println(tilingProblem(4));
}
public static int tilingProblem(int n) {
	if(n==1||n==0) {
		return 1;
	}
	int fnm1=tilingProblem(n-1);
	int fnm2=tilingProblem(n-2);
	int t=fnm1+fnm2;
	return t;
}
}

