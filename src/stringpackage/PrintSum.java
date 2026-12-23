package stringpackage;

public class PrintSum {
public static void main(String[]args){
	 String s="Hell083929";
	 char ch[]=s.toCharArray();
	 int sum=0;
	 for(int i=0;i<ch.length;i++) {
		 if(ch[i]>='0'&&ch[i]<='9') {
			 sum+=ch[i]-'0';
		 }
	 }
	 System.out.println(sum);
}
}
