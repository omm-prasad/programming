package Program;

import java.util.List;
import java.util.Optional;

public class MaximumNumber {
   public static void main(String[] args) {
	List<Integer> list=List.of(1,2,3,4,5,3,178);
	Optional<Integer> op=list.stream().distinct().sorted((i,j)->j-i).findFirst();
System.out.println(op);
}
}
