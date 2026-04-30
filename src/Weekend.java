import java.time.LocalDate;
import java.time.DayOfWeek;

public class Weekend {

	public static void main(String[] args) {

		LocalDate today = LocalDate.now();
		DayOfWeek day = today.getDayOfWeek();

		if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
			System.out.println("Weekend!");
		} else {
			long daysToWeekend = DayOfWeek.SATURDAY.getValue() - day.getValue();;
			System.out.println("Weekend is in: " + daysToWeekend + " days");
		}

	}

}
