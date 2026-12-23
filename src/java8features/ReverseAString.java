package java8features;

@FunctionalInterface
interface A {
	void rev(String s);
}

public class ReverseAString {
	public static void main(String[] args) {
        A rev=(s)->{
        	  System.out.println(new StringBuffer(s).reverse());
        	 
        };
        rev.rev("Barish");
        
	}
}
