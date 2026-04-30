import java.time.LocalDate;

public class DayOfWeek {

	public static void main(String[] args) {
		
		LocalDate today = LocalDate.now();
		System.out.println("Today is: " + today.getDayOfWeek());

	}

}
