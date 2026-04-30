import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class BirthdayCalc {

	public static void main(String[] args) {
		
		LocalDate today = LocalDate.now();
		LocalDate birthday = LocalDate.of(2004, 12, 21);
		
		long daysSince = ChronoUnit.DAYS.between(birthday, today);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy");
		
	    System.out.println("Today is " + today.format(fmt) + " – since the birthday on " + birthday.format(fmt) + ", " + daysSince + " days have passed.");
	    
	    LocalDate birthday2 = LocalDate.of(today.getYear(), 12, 21);
	    long daysToBirthday = ChronoUnit.DAYS.between(today, birthday2);
	    
	    System.out.println("Days to birthday this year: " + daysToBirthday);
	    
	   
		

	}

}
