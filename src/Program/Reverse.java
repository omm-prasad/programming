package Program;

public class Reverse {
	public static void main(String[] args) {
        int n=1213;
        int num=n;
        int rev=0;
        
        while(n>0) {
        	  int rem=n%10;
        	  rev=rev*10+rem;
        	  n=n/10;
        }
        if(num==rev) {
        	  System.out.println("is it palindrome");
        }else {
        	System.out.println("it is not palindrome"+" "+rev);
        }
	}
}
