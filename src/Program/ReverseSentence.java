package Program;

public class ReverseSentence {
  public static void main(String[] args) {
	  String str="Hello world";
	  String arr[]=str.split(" ");
	  String sol="";
	  
	  for(int i=0;i<arr.length;i++) {
		  char ch[]=arr[i].toCharArray();
		  
		  for(int j=ch.length-1;j>=0;j--) {
			  sol+=ch[j];
		  }
}
	  System.out.println(sol);
  }
}
