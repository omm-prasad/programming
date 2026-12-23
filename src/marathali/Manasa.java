package marathali;

public class Manasa {
   public static void main(String[]args) {
	   String s="malayalam";
	   int st=0;
	   int end=s.length()-1;
	   
	   while(st<end) {
		   if(s.charAt(st)!=s.charAt(end)) {
			   System.out.println("it is not palindrome");
			   return;
		   }
		   st++;
		   end--;
	   }
	   System.out.println("it is palindrome ");
	   
   }
}
