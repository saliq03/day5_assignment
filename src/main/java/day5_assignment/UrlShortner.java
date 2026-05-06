package day5_assignment;

import java.util.Scanner;

public class UrlShortner {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter title:");
		String title=sc.nextLine();
       
		String url=title.toLowerCase().replaceAll("[^a-zA-Z0-9 ]","").replaceAll(" ", "_");
		System.out.println("Url: "+url);
		sc.close();
	}

}
