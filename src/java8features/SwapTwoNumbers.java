package java8features;

@FunctionalInterface
interface Swap{
	void swap(int a,int b);
}
public class SwapTwoNumbers {
  public static void main(String[] args) {
	Swap obj=(a,b)->{
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a);
		System.out.println(b);
	};
	obj.swap(5, 7);
}
}
