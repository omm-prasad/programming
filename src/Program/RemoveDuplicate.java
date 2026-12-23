package Program;

public class RemoveDuplicate {
public static void main(String[] args) {
	String str="appnacollege";
	boolean b[]=new boolean[25];
	int index=0;
	StringBuilder sb=new StringBuilder();
	
	System.out.println(removeDuplicate(str,b,index,sb));
	
}
public static StringBuilder removeDuplicate(String str,boolean b[],int index,StringBuilder sb) {
	if(index==str.length()) {
		return sb;
	}
	char currChar=str.charAt(index);
	if(b[currChar-'a']==true) {
		removeDuplicate(str,b,index+1,sb);
	}else {
		b[currChar-'a']=true;
		removeDuplicate(str,b,index+1,sb.append(currChar));
	}
	return sb;
	
	
}
}
