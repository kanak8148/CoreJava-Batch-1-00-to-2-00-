package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDate {

	public static void main(String[] args) throws ParseException {

		/*
		 * Date today = new Date();
		 * 
		 * System.out.println(today);
		 * 
		 * SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		 * 
		 * String ddd = sdf.format(today); System.out.println(ddd);
		 * 
		 * // System.out.println( sdf.format(today));
		 */

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String str = "2005-03-25";

		System.out.println(sdf.parse(str));

	}

}
