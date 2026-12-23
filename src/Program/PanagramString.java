package Program;
//if a string contains all the character of lowersase and uppercase then it is known as PAnagram String/
//indexOf method is used to check a character is present
//in loop we can use character
public class PanagramString {
    public static void main(String[] args) {
    	String str="abcdefhnjkjwnkfjcnf";
       System.out.println( panagram(str));
	}
    public static boolean panagram(String str) {
    	     char ch[]=str.toCharArray();
    	     int a[]=new int[26];
    	     for(int i=0;i<ch.length;i++) {
    	    	    a[ch[i]-97]++;
    	    		 
    	    	 }
    	     for(int i=0;i<a.length;i++) {
    	    	   if(a[i]==0) {
    	    		   return false;
    	    	   }
    	     }
    	     return true;
    	   
    	     }
    }

