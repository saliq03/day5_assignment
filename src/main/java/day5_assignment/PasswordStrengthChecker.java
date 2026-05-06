package day5_assignment;

import java.util.Scanner;

public class PasswordStrengthChecker {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter password:");
		String password=sc.nextLine();
		checkPassword(password);
		
		sc.close();

	}
	
 public static void checkPassword(String password) {
	boolean hasUpperCase=false;
	boolean hasLowerCase=false;
	boolean hasDigit=false;
	boolean hasSpecialChar=false;
	
	for(int i=0;i<password.length();i++) {
		char ch=password.charAt(i);
		if(Character.isUpperCase(ch)) hasUpperCase=true;
		else if(Character.isLowerCase(ch)) hasLowerCase=true;
		else if(Character.isDigit(ch))hasDigit=true;
		else hasSpecialChar=true;
	}
	
	if(password.length()>=8 && hasUpperCase && hasLowerCase && hasDigit && hasSpecialChar) {
		System.out.println("Strong Password");
	}
	else if(password.length()<8) {
		System.out.println("Password to short");
	}
	else {
		System.out.println("Weak Password");
	}
 }

}
