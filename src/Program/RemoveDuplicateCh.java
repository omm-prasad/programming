package Program;

public class RemoveDuplicateCh {
   public static void main(String[] args) {
	String str="hhelo   woorlld";
	
	int a[]=new int[26];
	char ch[]=str.toCharArray();
	for(int i=0;i<ch.length;i++) {
		if(ch[i]==' ') {
			continue;
		}
		int index=ch[i]-'a';
		a[index]=a[index]+1;
		if(a[index]==1) {
			System.out.print(ch[i]);
		}
		
	}
}
}
