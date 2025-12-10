package Basic2;
class Animal_a{
	void eat() {
		System.out.println("animal is eating");
	}
}
class Dog_a extends Animal_a{
	void barks() {
		System.out.println("Dog is Barking");
	}
}
class puppy_a extends Dog_a{
	void weep() {
		System.out.println("Puppy is weaping");
	}
}

public class Multilevel_inh {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		puppy_a puppy = new puppy_a();
puppy.eat();
puppy.barks();
puppy.weep();

	}

}
