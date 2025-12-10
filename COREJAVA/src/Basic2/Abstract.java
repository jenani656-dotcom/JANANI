 package Basic2;
 abstract class ele{
	 int a=10;
	 abstract void meth1();
	 abstract void meth2();
	 void me(){
		 System.out.println("normal");
	 }
 }
 
abstract class Animal{
	  abstract void Sound();
	void eat() {
		System.out.println("this is animal eat fooed");
	}
}
class Dog extends Animal{
	void Sound() {
		System.out.println("Dog barks");
	}
}

public class Abstract{
	
	public static void main(String[]args) {
		Animal a= new Dog();
		a.Sound();
		a.eat();
		
	}
}