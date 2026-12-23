package BinarySearchTree;

public class Birthday {
   public static void main(String[] args) {
	String s="Bossss";
	char ch[]=s.toCharArray();
	int count=0;
	
	for(int i=0;i<ch.length-1;i++) {
		
		if(ch[i]==ch[i+1]) {
			
			count++;
				if(count%2!=0 || count%2==0) {
				ch[i+1]='@';
			}
		}
	}
	System.out.println(ch);
}
}
