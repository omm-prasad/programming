package marathali;

public class AmstrongNumber {
     public static void main(String[]args) {
    	   int n=153;
    	  
    	   int sum=0;
    	   int num=n;
    	   while(n>0) {
    		   int rem=n%10;
    		    sum=sum+rem*rem*rem;
    		    n=n/10;
    	   }
    	   if(sum==num) {
    		   System.out.println("Amstrong numner");
    	   }else {
    		   System.out.println("Not amstrong number");
    	   }
     }
}
