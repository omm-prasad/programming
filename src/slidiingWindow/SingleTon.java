package slidiingWindow;

public class SingleTon {
	static SingleTon singleton;
	public static SingleTon singleTon() {
		if(singleton==null) {
			singleton=new SingleTon();
			return singleton;
		}
		return singleton;
	}
  public static void main(String[] args) {
	   System.out.println("1st is"+singleTon());
	   System.out.println("2nd is"+singleTon());
	   System.out.println("3rd is"+singleTon());
	   
	
}
}
