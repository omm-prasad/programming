package dynamicProgramming;

public class NumberFactors {
	
  public static int numberFactor(int n) {
	  if(n==1) {
		  return 1;
	  }
	 int res= numberFactor(n-1);
	 return res*n;
  }
  public static void main(String[] args) {
	  int n=5;
	System.out.println(numberFactor(n));
}
}
