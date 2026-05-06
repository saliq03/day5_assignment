package day5_assignment;

import java.util.Scanner;

public class EmailValidator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter email:");
		String email=sc.nextLine();
		
		if(email.contains("@") && email.endsWith("company.com") && !email.contains(" ")) {
			System.out.println("Valid Email");
		}
		else {
			System.out.println("Invalid Email");
		}
     
		sc.close();
		
	}

}
