package dailyPratice;
//longest substring without repeating character
public class M {
  public static void main(String[] args) {
	  String s = "abcabcbb";
	  String s1="";
	  String s2="";
	  for(int i=0;i<s.length();i++) {
		  
		  for(int j=i;j<s.length();j++) {
			  char ch=s.charAt(j);
			  if(!s1.contains(ch+"")) {
				  s1+=ch;
			  }
			  else {
				  break;
			  }
		  }
		  if(s1.length()>s2.length()) {
			  s2=s1;
			  s1="";
		  }
		  s1="";
	  }
	  System.out.println(s2);
}
}
