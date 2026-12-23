package stringpackage;

public class ReverseString {
   public static void main(String[]args) {
	   String s="HELllo123@#$Baby";
	   String uc="";
	   String lc="";
	   String sp="";
	   String num="";
	  
	   char ch[]=s.toCharArray();
	   
	 for(int i=0;i<ch.length;i++) {
		 if(ch[i]>='A'&&ch[i]<='Z') {
			 uc+=ch[i];
			
		 }
		 else if((ch[i]>='a')&& (ch[i]<='z')) {
			 lc+=ch[i];
		 }
		 else if(ch[i]>='0'&& ch[i]<='9') {
			 num+=ch[i];
			 
		 }
		 else {
			 sp+=ch[i];
		 }
	 }
	 System.out.println(uc+lc+num+sp);
   }
}
