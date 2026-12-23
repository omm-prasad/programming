package oopsconcept;

public class D {
	int age;
	String name;
	D(int age,String name){
		this.age=age;
		this.name=name;
	}
 public static void main(String[] args) {
	D d=new D(21,"hii");
	D d1=new D(21,"hii");
	
	System.out.println(d.equals(d1));
}
 public  boolean  equals(Object obj) {
	 D d1=(D)obj;
     if(this.name==d1.name &&this.age==d1.age)   {
    	 return true;
     }
     return false;
 }
}
