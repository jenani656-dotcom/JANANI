package Basic2;

import java.util.Scanner;

public class B3 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the temperature");
int temp=sc.nextInt();
if(temp < 20) {
	System.out.println("Cold");
}
else if(temp<=30) {
	System.out.println("Warm");
	}
else {
	System.out.println("Hot");
}
	}

}
