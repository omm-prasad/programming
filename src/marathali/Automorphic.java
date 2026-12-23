package marathali;

public class Automorphic {
   public static void main(String []args) {
	   int n=25;
	   int auto=n*n;
	   int count=0;
	   int rev=0;
	   
	   int temp=auto;
	   while(auto>0) {
		   if(count==2) {
			   break; }
		   int rem=auto%10;
		   rev=rev*10+rem;
		   count++;
		   
	   }
	   if(n==rev) {
		   System.out.println("Auto morphic n umber");
	   }else {
		   System.out.println("is not Autom morphic number ");
	   }
   }
}
