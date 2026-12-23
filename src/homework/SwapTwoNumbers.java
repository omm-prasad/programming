package homework;

public class SwapTwoNumbers {
public static void main(String[] args) {
	int a=10;
	int b=2;
	
	a+=b;
	b=a-b;
	a=a-b;
	
	System.out.println(a);
	System.out.println(b);
	
}
}
