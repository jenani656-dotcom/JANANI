package Basic2;
 class Salary {
void salary() {
	System.out.println("enter salary");
}
}
class Job extends Salary{
void Salary() {
	System.out.println("Bonus");
}
}
public class Salary1 {
	public static void main(String[] args) {
	Job a= new Job ();
	a.Salary();
}
}