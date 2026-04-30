import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class BirthdayInfo {

    public static void main(String[] args) {

        if (args.length < 3) {
            System.out.println("Usage: java BirthdayInfo <year> <month> <day>");
            return;
        }

        int year  = Integer.parseInt(args[0]);
        int month = Integer.parseInt(args[1]);
        int day   = Integer.parseInt(args[2]);

        LocalDate birthday = LocalDate.of(year, month, day);
        LocalDate today    = LocalDate.now();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        // 1. Birthday
        System.out.println("Birthday: " + birthday.format(fmt));

        // 2. Day of week
        System.out.println("Day of the week: " + formatDayOfWeek(birthday.getDayOfWeek()));

        // 3. Leap year
        if (isLeapYear(year)) {
            System.out.println(year + " is a leap year");
        }

        // 4. Western zodiac
        System.out.println("Western zodiac: " + getWesternZodiac(month, day));

        // 5. Chinese zodiac
        int chineseYear = (month == 1 || (month == 2 && day < 4)) ? year - 1 : year;
        String[] animals = {"Rat","Ox","Tiger","Rabbit","Dragon","Snake",
                "Horse","Goat","Monkey","Rooster","Dog","Pig"};
        String chineseSign = animals[(chineseYear - 1900) % 12];
        boolean chineseWarning = (month == 1 || (month == 2 && day <= 3));
        if (chineseWarning) {
            System.out.println("Chinese zodiac: " + chineseSign +
                    " (warning: possible inaccuracy for Jan 21-Feb 3, simplified boundary Feb 4)");
        } else {
            System.out.println("Chinese zodiac: " + chineseSign);
        }

        // blank line
        System.out.println();

        // 6. Today and days since birthday
        long daysSince = ChronoUnit.DAYS.between(birthday, today);
        System.out.println("Today is " + today.format(fmt) +
                " - since the birthday on " + birthday.format(fmt) +
                ", " + daysSince + " days have passed.");

        // 7. Age
        Period age = Period.between(birthday, today);
        System.out.println("Age today: " + age.getYears() + " years, " +
                age.getMonths() + " months, " + age.getDays() + " days.");

        // 8. Birthday this year
        int thisYear = today.getYear();
        LocalDate birthdayThisYear;
        if (month == 2 && day == 29 && !isLeapYear(thisYear)) {
            birthdayThisYear = LocalDate.of(thisYear, 2, 28);
        } else {
            birthdayThisYear = LocalDate.of(thisYear, month, day);
        }

        if (!birthdayThisYear.isBefore(today)) {
            long daysUntil = ChronoUnit.DAYS.between(today, birthdayThisYear);
            System.out.println("Birthday is in " + daysUntil + " days (this year).");
        } else {
            long daysAgo = ChronoUnit.DAYS.between(birthdayThisYear, today);
            System.out.println("Birthday was " + daysAgo + " days ago (this year).");

            int nextYear = thisYear + 1;
            LocalDate nextBirthday;
            if (month == 2 && day == 29 && !isLeapYear(nextYear)) {
                nextBirthday = LocalDate.of(nextYear, 2, 28);
            } else {
                nextBirthday = LocalDate.of(nextYear, month, day);
            }
            long daysToNext = ChronoUnit.DAYS.between(today, nextBirthday);
            System.out.println("Next birthday: " + nextBirthday.format(fmt) +
                    " (" + formatDayOfWeek(nextBirthday.getDayOfWeek()) + "), in " + daysToNext + " days.");
        }
    }

    static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    static String formatDayOfWeek(DayOfWeek dow) {
        switch (dow) {
            case MONDAY:    return "Monday";
            case TUESDAY:   return "Tuesday";
            case WEDNESDAY: return "Wednesday";
            case THURSDAY:  return "Thursday";
            case FRIDAY:    return "Friday";
            case SATURDAY:  return "Saturday";
            case SUNDAY:    return "Sunday";
            default:        return "";
        }
    }

    static String getWesternZodiac(int month, int day) {
        if ((month == 12 && day >= 22) || (month == 1 && day <= 19)) return "Capricorn";
        if ((month == 1 && day >= 20) || (month == 2 && day <= 18)) return "Aquarius";
        if ((month == 2 && day >= 19) || (month == 3 && day <= 20)) return "Pisces";
        if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) return "Aries";
        if ((month == 4 && day >= 20) || (month == 5 && day <= 20)) return "Taurus";
        if ((month == 5 && day >= 21) || (month == 6 && day <= 20)) return "Gemini";
        if ((month == 6 && day >= 21) || (month == 7 && day <= 22)) return "Cancer";
        if ((month == 7 && day >= 23) || (month == 8 && day <= 22)) return "Leo";
        if ((month == 8 && day >= 23) || (month == 9 && day <= 22)) return "Virgo";
        if ((month == 9 && day >= 23) || (month == 10 && day <= 22)) return "Libra";
        if ((month == 10 && day >= 23) || (month == 11 && day <= 21)) return "Scorpio";
        if ((month == 11 && day >= 22) || (month == 12 && day <= 21)) return "Sagittarius";
        return "Unknown";
    }
}