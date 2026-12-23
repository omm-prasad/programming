package stringpackage;

public class PlainDrome {
   public static void main(String[]args) {
	  String s="madamjid";
	  int start=0;
	  int end=s.length()-1;
	  boolean b=true;
	  while(start<end) {
		  if(s.charAt(start)!=s.charAt(end)){
			  b=false;
			  break;
		  }
		  else {
			  start++;
			  end--;
		  }
		 
	  }
	  if(b) {
		  System.out.println("it is a palindrome number");
	  }else {
		  System.out.println("it is  not a palindrome number");
	  }
	  
   }
}
