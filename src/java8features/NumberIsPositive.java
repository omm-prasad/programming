package java8features;

@FunctionalInterface
interface Number {
	boolean num(int a);
}

public class NumberIsPositive {
	public static void main(String[] args) {
          Number num=(a)->{
        	    boolean b=a%2==0?true:false;
        	    return b;
          };
          System.out.println(num.num(10));
	}
}
