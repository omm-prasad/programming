package oopsconcept;

public class SingleTon {
	private static SingleTon obj;
	private SingleTon() {
		
	}
  public static void main(String[] args) {
	  SingleTon s1=m1();
	  SingleTon s2=m1();
	  System.out.println(s1.hashCode());
	  System.out.println(s2.hashCode());
	  
}
  public static SingleTon m1() {
	 
	  if(obj==null) {
		  obj=new SingleTon();
	  }
	  return obj;
  }
}
