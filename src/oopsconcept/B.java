package oopsconcept;

 interface CAR {
    void start();
    void speed();
}
public class B implements CAR{
	public void start() {
		System.out.println("Engine start");
	}
	public void speed() {
		System.out.println("speed is 100");
	}
	public static void main(String[] args) {
		CAR c=new B();
		c.start();
	}
}
