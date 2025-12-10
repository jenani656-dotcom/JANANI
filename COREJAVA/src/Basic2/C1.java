 package Basic2;

public class C1 {
	C1(){
		System.out.println("constructor");
	}
C1(int a){
	System.out.println("Constructor"+a);
}
void M1() {
	System.out.println("class1");
}
public static void main(String[] args) {
		// TODO Auto-generated method stub
	C1 obj1=new C1();
	C1 obj2 =new C1(10);
	obj1.M1();
	obj2.M1();
	

	}

}
