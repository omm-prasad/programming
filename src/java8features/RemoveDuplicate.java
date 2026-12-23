package java8features;

@FunctionalInterface
interface Remove{
	String remove(String s);
}
public class RemoveDuplicate {
	public static void main(String[] args) {
        
        
       Remove remove=(s)->{
        	  String s1="";
        	  char ch1[]=s.toCharArray();
        	  for(char ch:ch1) {
        		  if(!s1.contains(ch+"")) {
        		  s1+=ch;
        		  }
        	  }
        	  return s1;
        };
       System.out.println( remove.remove("java is easy"));
        
	}
}
