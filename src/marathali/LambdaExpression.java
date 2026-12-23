package marathali;

import java.util.Optional;

public class LambdaExpression {
  
	
	public static void main(String[] args) {
		String name=;
		String name1=Optional.ofNullable(name).orElseThrow(()->new RuntimeException("user has not given name"));
		System.out.println(name1);
	}
}
