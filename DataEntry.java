package courseProject;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DataEntry {
	
	private static Scanner input = new Scanner(System.in);
	
	public static String getString(String prompt) {
		System.out.print(prompt);
		return input.nextLine();
	}
	
	public static String getString(String prompt, int maxLength) {
		String value;
		
		do {
			
			System.out.print(prompt);
			value = input.nextLine();
			
			if(value.isBlank() || value.length() > maxLength) {
				System.out.println("Invalid entry.");
			}
			
		} while(value.isBlank() || value.length() > maxLength);
		
		return value;
	}
	
	public static String getNumericString(String prompt, int length) {
		String value;
		
		do {
			
			System.out.print(prompt);
			value = input.nextLine();
			
			if(!value.matches("\\d{" + length + "}")) {
				System.out.println("Must be exactly " + length + " digits.");
			}
		}
		
		while(!value.matches("\\d{" + length + "}"));
		return value;
	}
	
	public static int getInt(String prompt) {
		System.out.print(prompt);
		return Integer.parseInt(input.nextLine());
	}
	
	public static int getInt(String prompt, int min, int max) {
		int value;
		
		do {
			value = getInt(prompt);
		} while(value < min || value > max);
		
		return value;
	}
	
	public static double getDouble(String prompt) {
		System.out.print(prompt);
		return Double.parseDouble(input.nextLine());
	}
	
	public static double getDouble(String prompt, double min, double max) {
		
		double value;
		
		do {
			value = getDouble(prompt);
		} while(value < min || value > max);
		
		return value;
	}
	
	public static String getDate(String prompt) {
		String value;
		
		while (true) {
			System.out.print(prompt);
			value = input.nextLine();
			
			try {
				LocalDate.parse(value);
				return value;
				
			} catch (DateTimeParseException e) {
				System.out.println("Invalid date. Enter a valid date (YYYY-MM-DD).");
			}
		}
	}

}
