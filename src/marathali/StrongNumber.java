package marathali;

public class StrongNumber {
  public static void main(String[]args) {
	  int n=145;
	  int num=n;
	  int sum=0;
	  int fact=1;
	  while(n>0) {
		  int rem=n%10;
		  for(int i=1;i<=rem;i++) {
			  fact=fact*i;
		  }
		  sum+=fact;
		  fact=1;
		  n=n/10;
	  }
	  if(num==sum) {
		  System.out.println("It is strong number");
	  }
	  else {
		  System.out.println("it is not a strong number");
	  }
  }
}
