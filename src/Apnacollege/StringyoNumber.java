package Apnacollege;

public class StringyoNumber {
  public static void main(String[] args) {
	String str="198";
	int num=0;
	for(int i=0;i<str.length();i++) {
		num=num*10+(str.charAt(i)-48); //in this 48 place we have to write '0'
	}
	System.out.println(num);
}
}
