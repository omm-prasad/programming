package homework;

public class FindTheOccurence {
  public static void main(String[] args) {
	String s="javaiseasy";

	int a[]=new int[127];
	for(int i=0;i<s.length()-1;i++) {
		a[s.charAt(i)]++;
	}
	for(int i=0;i<a.length;i++) {
		if(a[i]==0) {
			continue;
		}
		System.out.println("The occurence is:"+(char)i+"="+a[i]);
	}
}
}
