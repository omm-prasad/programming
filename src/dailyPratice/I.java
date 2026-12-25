package dailyPratice;
//check palindrome or not
public class I {
  public static void main(String[] args) {
	String s="madam";
	int i=0;
	int j=s.length()-1;
	System.out.println(m1(s,i,j));
	
}
  public static boolean m1(String s,int i,int j) {
	  if(i>j || i==j) {
		  return true;
	  }
	  if(s.charAt(i)!=s.charAt(j)) {
		  return false;
	  }
	  boolean b=m1(s,i+1,j-1);
	  return b;
  }
}
