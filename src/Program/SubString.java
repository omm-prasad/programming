package Program;

public class SubString {
   public static void main(String[] args) {
	String s="abc";
	char ch[]=s.toCharArray();
	for(int i=0;i<ch.length;i++) {
		for(int j=i;j<ch.length;j++) {
		
			for(int k=i;k<=j;k++) {
				System.out.print(ch[k]);
			}
			System.out.println();
		}
		System.out.println();
	}
}
}
