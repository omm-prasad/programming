package Apnacollege;

public class CalculateThePower {
  public static void main(String[] args) {
	 int n=2;
	 
	int res= calculateThePower(n,4);
	System.out.println(res);
}
  public static int calculateThePower(int n,int p) {
	  int res=1;
	  if(p==1) {
		  res=n*p;
		  return res;
	  }
	  res=calculateThePower(n,p-1);
	  res=res*n;
	  return res;
  }
}
