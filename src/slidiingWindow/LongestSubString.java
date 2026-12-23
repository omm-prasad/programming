package slidiingWindow;

public class LongestSubString {
   public static void main(String[] args) {
	   String s="cbdef";
	   String s1="";
	   String s2="";
	  for(int i=0;i<s.length();i++) {
		  for(int j=i;j<s.length();j++) {
			  if(s1.indexOf(s.charAt(j))==-1) {
				  s1+=s.charAt(j);
			  }else {
				  break;
			  }
		  }
		  if(s2.length()<s1.length()) {
			  s2="";
			  s2=s1;
			  s1="";
		  }
		  s1="";
	  }
	  System.out.println(s2);
	   
}
   
   
}
