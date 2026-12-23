package Group;

public class NonRepeatingCharacter {
  public static void main(String[] args) {
	String s="babysona";
	System.out.println("First Non repeating character index is=>"+norepeat(s));
	
	
}
  public static int norepeat(String s) {
	  for(int i=0;i<s.length();i++) {
		  int count=0;
		  for(int j=0;j<s.length();j++) {
			  if(s.charAt(i)==s.charAt(j)) {
				  count++;
			  }
		  }
		  if(count==1) {
			  System.out.println("First Non-Repeating character is=>"+s.charAt(i));
			  System.out.println();
			  return i;
		  }
	  }
	  return 0;
  }
}
