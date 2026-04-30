import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class HelloDate2 {
  public static void main(String[] args) {
	LocalDateTime now = LocalDateTime.now();
	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm");
	System.out.println("Hello! Today is: " + now.format(fmt));
  
    LocalDate today = LocalDate.now();
    System.out.println("Today is: " + today.getDayOfWeek());
  
    LocalDate oct1st = LocalDate.of(2025, 10, 1);
    long daysSince = ChronoUnit.DAYS.between(oct1st, today); 
    System.out.println("Oct 1st was " + daysSince + " days ago.");
  
    LocalDate inSevenDays = today.plusDays(7);
    System.out.println("The day in seven days is: " + inSevenDays);
    
    LocalDate inHundredDays = today.plusDays(100);
    System.out.println("The day in hundred days is: " + inHundredDays);
    
    LocalDate NewYearEve = LocalDate.of(2026, 12, 31);
    long daysUntil = ChronoUnit.DAYS.between(today, NewYearEve);
    System.out.println("Days until New Year's Eve: "+ daysUntil);

    
  }
}