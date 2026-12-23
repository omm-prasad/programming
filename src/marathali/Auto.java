  package marathali;

public class Auto {
  public static void main(String[]args) {
	  int n=24 ;
	  int num=n;
	  int sqr=n*n;
	  boolean flag=false;
	  
	  while(n>0) {
		 
		  if(n%10==sqr%10) {
			  flag=true;
			  n/=10;
			  sqr/=10;
		  }
		  else {
			  flag=false;
			  break;
		  }
			  
     } 
	  if(flag) {
		  System.out.println("true");
	  }else {
		  System.out.println("false");
		  
	  }
  }
}
