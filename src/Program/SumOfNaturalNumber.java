package Program;

public class SumOfNaturalNumber {
public static void main(String[] args) {
	int n=10;
	System.out.println(sumOfNumber(n));
}
public static int sumOfNumber(int n) {
	if(n==1) {
		return 1;
	}
	int nm1=sumOfNumber(n-1);
	int sum=n+sumOfNumber(n-1);
	return sum;
	
}
}
