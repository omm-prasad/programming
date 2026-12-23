package Program;

public class LowerToUpper {
	public static void main(String[] args) {
        String str="ello";
        char ch[]=str.toCharArray();
        
        for(int i=0;i<ch.length;i++) {
        	  if(ch[i]>='a'&&ch[i]<='z') {
        		  ch[i]=(char) (ch[i]-32);
        	  }
        }
        System.out.print(ch);
        }
}
