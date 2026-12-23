package Program;

public class ConvertString {
public static void main(String[] args) {
	int n=4000;
	convertstring(n);
	
	}
public static void convertstring(int n) {
	String str[]= {"zero","one","two","three","four","five","six","seven","eight","nine"};
	
	if(n==0) {
		return;
	}
	
	int rem=n%10;
	 n=n/10;
	 convertstring(n);
	 System.out.print(str[rem]+" ");
	
	
}

}
