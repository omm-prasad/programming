package java8features;

@FunctionalInterface
interface Reverse{
	int num(int num);
}
public class ReverseANumber {
public static void main(String[] args) {
	Reverse rev=(num)->{
		int reve=0;
		while(num>0) {
			int rem=num%10;
			 reve=reve*10+rem;
			num=num/10;
		}
		return reve;
	};
	System.out.println(rev.num(102));
}
}
