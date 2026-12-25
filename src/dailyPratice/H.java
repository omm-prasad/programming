package dailyPratice;

//reverse a string
public class H {
 public static void main(String[] args) {
	String s="barsha";
	StringBuilder sb=new StringBuilder();
	for(int i=s.length()-1;i>=0;i--) {
		sb.append(s.charAt(i));
		
	}
	System.out.println(sb);
}
}
