package SelfStudy;

public class Asci {
  public static void main(String[] args) {
	String s="abc";
	StringBuffer sb=new StringBuffer();
	int n=2;
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		int value=ch+n;
		value+=1;
		char res=(char)value;
		sb.append(res);
	}
	System.out.println(sb);
}
}
