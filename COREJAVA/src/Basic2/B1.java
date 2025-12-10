package Basic2;

import java.util.Scanner;

public class B1 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the total amount");
		int amount=sc.nextInt();
		if(amount <500)
		{
			System.out.println("0% discount");
		}
		else if(amount>=500&&amount<=1000){
			System.out.println("5% discount");
			
		}
		else if(amount>=1000){
			System.out.println("10% discount");
			
		}
	

	}

}
