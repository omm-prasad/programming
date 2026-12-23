package slidiingWindow;

public class LengthOfTheString {
  public static void main(String[] args) {
     String s="abcde";
     int length=-1;
    length= length(s,0);
    System.out.println(length);
}
  public static int length(String s,int n) {
	  int count=0;
	  if(n==s.length()-1) {
		  return count+1;
	  }
	  count=length(s,n+1);
	  count+=1;
	  return count;
  }
}
