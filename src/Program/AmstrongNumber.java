package Program;

public class AmstrongNumber {
public static void main(String[] args) {
	int n=153;
	int num=n;
	int sum=0;
	
	while(n>0) {
		int rem=n%10;
		int sqr=rem*rem*rem;
	    sum=sum+sqr;
	    n=n/10;
	   
	    
	}     
	if(sum==num) {
		System.out.println("Amstrong number");
	}else {
		System.out.println(" non Amstrong number");
	}
}
}
