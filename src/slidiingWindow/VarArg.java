package slidiingWindow;

import java.util.Arrays;

public class VarArg {
	public static void m1(int...x) {
		System.out.println(Arrays.toString(x));
	}
  public static void main(String[] args) {
	 m1(20,20,30,30);
	  
   }
}
