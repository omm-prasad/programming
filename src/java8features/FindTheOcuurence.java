package java8features;

@FunctionalInterface
interface Occ{
	int[] occu(String s);
}
public class FindTheOcuurence {
  public static void main(String[] args) {
	Occ a=(s)->{
		int b[]=new int[127];
		char ch[]=s.toCharArray();
		for(char ch1:ch) {
			b[ch1]++;
		}
		return b;
	};
	int b[]=(a.occu("java is easy"));
	for(int i=0;i<b.length;i++) {
		if(b[i]==0) continue;
		System.out.println((char)i+"=>"+b[i]);
	}
}
}
