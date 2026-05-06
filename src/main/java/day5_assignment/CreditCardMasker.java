package day5_assignment;

import java.util.Scanner;

public class CreditCardMasker {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Card Number:");
		String cardNumber=sc.nextLine();
		
		String maskedCardNumber="****_****_****_"+cardNumber.substring(cardNumber.length()-4);
		
		System.out.println("Masked card number: "+maskedCardNumber);
		
		sc.close();

	}

}
