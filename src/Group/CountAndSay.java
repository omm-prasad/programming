package Group;

public class CountAndSay {
 public static void main(String[] args) {
	int n=6;
	String s="1";
	int count=1;
	StringBuffer sb=new StringBuffer();
	
	while(count<n) {
		int a[]=new int[10];
		char ch[]=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			
		if((ch[i]>='1')&&(ch[i]<='9')) {
			a[ch[i]-'0']++;
			
		}
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]==0) {
				continue;
			}else {
				sb.append(a[i]+"");
				sb.append(i);
			}
		}
		a=new int[0];
		s=sb.toString();
		sb.setLength(0);
		
		System.out.println(s);
			count++;
		}
	}
 }

