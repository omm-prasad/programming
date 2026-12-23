package homework;

public class RemoveTheDuplicate {
public static void main(String[] args) {
	String s="java is easy";
	String s1="";
	for(int i=0;i<s.length()-1;i++) {
		for(int j=1;j<s.length();j++) {
			if(!s1.contains(s.charAt(i)+"")) {
				s1+=s.charAt(i);
				
			}
		}
	}
	System.out.println(s1);
}
}
