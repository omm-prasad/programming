package marathali;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicates {
  public static void main(String[] args) {
	int a[]= {1,1,2,3,3,4,1,2,3,4,5};
	int b[]=Arrays.stream(a).distinct().toArray();
	System.out.println(Arrays.toString(b));
     
}
}
