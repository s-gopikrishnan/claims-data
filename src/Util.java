import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.time.temporal.ChronoUnit;
import java.time.ZoneId;
import java.time.LocalDate;

public class Util {

	public static Result createResult() {
		System.out.println("Creating new Result object");
		return new Result();
	}

	public static Date addDays(Date baseDate, int days) {
		System.out.println("Add Days: Base: " + baseDate + " Days: " + days);
		Calendar cal = Calendar.getInstance();
		cal.setTime(baseDate);
		cal.add(Calendar.DAY_OF_YEAR, days);
		System.out.println("Returning: " + cal.getTime());
		return cal.getTime();
	}

	public static Long getDiff(Date serviceDate, Date submissionDate, Date thresholdDate) {
		// Format for printing
		System.out.println("Unformatted serviceDate: " + serviceDate);
		System.out.println("Unformatted submissionDate: " + submissionDate);
		System.out.println("Unformatted thresholdDate: " + thresholdDate);

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");

		System.out.println("Service Date    : " + sdf.format(serviceDate));
		System.out.println("Submission Date : " + sdf.format(submissionDate));
		System.out.println("Threshold Date  : " + sdf.format(thresholdDate));

		// Convert to LocalDate for days calculation
		LocalDate service = serviceDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate submission = submissionDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

		long daysBetween = ChronoUnit.DAYS.between(service, submission);
		System.out.println("Days Between Service and Submission: " + daysBetween + " days");

		// Compare submission with threshold
		boolean isWithinThreshold = !submissionDate.after(thresholdDate);
		System.out.println("Is within 180-day threshold? " + (isWithinThreshold ? "Yes" : "No"));

		return daysBetween;
	}
}
