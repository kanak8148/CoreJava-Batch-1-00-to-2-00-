package in.co.rays.date;

import java.time.LocalDate;

public class TestLocalDate {
	public static void main(String[] args) {

		LocalDate now = LocalDate.now();

		System.out.println(now);
		System.out.println(now.getDayOfYear());
		System.out.println(now.getDayOfMonth());
		System.out.println(now.getYear());

		LocalDate dob = LocalDate.of(2005, 3, 02);

		System.out.println(dob);
		System.out.println(dob.getDayOfYear());
		System.out.println(dob.getDayOfMonth());
		System.out.println(dob.getYear());

		int age = now.getYear()-dob.getYear();
		System.out.println("Your Age"+age);

	}
}