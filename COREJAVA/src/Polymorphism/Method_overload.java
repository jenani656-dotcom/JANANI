package Polymorphism;
class Poly{
	void Display() {
		System.out.println("simple function");
	}

void Display (int a) {
	System.out.println(a);
}
void Display(int a,int b) {
	if(a<b) {
System.out.println(a);
}
	else {
		System.out.println(b);
	}
}
}
public class Method_overload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("method overload");
Poly Obj = new Poly();
Obj.Display();
Obj.Display(5);
Obj.Display(22,8);

	}
	

}
