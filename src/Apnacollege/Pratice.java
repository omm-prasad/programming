package Apnacollege;

public class Pratice {
  public static void main(String[] args) {
	int n=1234;
	 int res=sumOfNumber(0,n);
	 System.out.println(res);
}
  public static int sumOfNumber(int sum,int n) {
	  int res=0;
	  if(n==0) {
		  return 0;
		  
	  }
	  res=sumOfNumber(sum=n%10,n=n/10);
	  res=res+sum;
	  return res;
	  
  }
}
