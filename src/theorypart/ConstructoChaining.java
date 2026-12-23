package theorypart;

public class ConstructoChaining {
	ConstructoChaining (){
		this(10);
		 System.out.println("1st");
	}
    ConstructoChaining (int x){
          this(10,20);
          System.out.println("2nd");
	}
    ConstructoChaining (int x,int y){  
    	    System.out.println("3rd");
    }
	 
  public static void main(String[] args) {
	  ConstructoChaining c=new ConstructoChaining();
	  c.m1();
	  System.out.println("main");
}
  public void m1() {
	  this();
  }
}
