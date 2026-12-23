package Group;

public class FindTheLongestSubString {
  public static void main(String[] args) {
	String s="kdhkfgsbfhfue";
	char ch[]=s.toCharArray();
	StringBuffer sb=new StringBuffer();
	String s1="";
	
	for(int i=0;i<ch.length-1;i++) {
		for(int j=i;j<ch.length-1;j++) {
		if(sb.indexOf(String.valueOf(ch[j]))==-1) {
			sb.append(ch[j]);
		}else {
			break;
		}
		
		
	}
		if(sb.length()>s1.length()) {
			s1=sb.toString();
		}
		sb.setLength(0);
	}
	System.out.println(s1);

  }
}
