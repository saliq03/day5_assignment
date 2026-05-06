package day5_assignment;

import java.util.Scanner;

public class UserNameGenerator {

	public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Full Name:");
		String fullName=sc.nextLine();
		String[] parts=fullName.split(" ");
		
		String userName;
		if(parts.length>=2) {
			userName=parts[0].toLowerCase()+"."+parts[parts.length-1].toLowerCase();	
		}else {
			userName=parts[0].toLowerCase();
		}
		System.out.println("UserName: "+userName);

		sc.close();
	}

}
