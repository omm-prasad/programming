package Program;

public class PalindromeNum {
  public static void main(String[] args) {
	String s="mada";
	System.out.println(palin(s));
  }
  public static boolean palin(String s) {
	char ch[]=s.toCharArray();
	int i=0;
	int j=ch.length-1;
	while(i<j) {
		if(ch[i]!=ch[j]) {
			
			return false;
		}
		
		i++;
		j--;
	}
	return true;
}
}
