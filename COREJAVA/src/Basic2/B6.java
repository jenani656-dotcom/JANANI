package Basic2;

import java.util.Scanner;

public class B6 {

	

			public static void main(String[] args) {
				Scanner sc =new Scanner(System.in);
				System.out.println("Enter the Mark");
		int Mark=sc.nextInt();
		System.out.println("Enter the Attendance");
		int Attendance=sc.nextInt();
		if(Mark >= 90) {
			if(Attendance>=95) {
			System.out.println("Full Scho0larship");
		}
		}
		else if(Mark>=80&&Mark<90) {
			if(Attendance >=90) {
			
			System.out.println("Partial scholorship");
			}
		}
		else if(Mark>=70&&Mark<80) {
			if(Attendance >=85) {
			
			System.out.println("consideration (maybe eligible)");
			}
		}    
		else {
			System.out.println("not eligible");
		}
			}
}
	