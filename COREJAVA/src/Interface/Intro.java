package Interface;
interface Vehicle{
	void start();
	abstract void new1();
	default void normal() {
		System.out.println("default");
	}
	static void n3() {
	System.out.println("static method");	
	}
}
class Car implements Vehicle{
	public void Static() {
	System.out.println("car is Starting");
	}
	public void new1() {
		System.out.println("nwe1 mathod implemented");
}
}
public class Intro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v = new Car ();
		v.start();
		v.normal();
		Vehicle.n3();
	}

}
