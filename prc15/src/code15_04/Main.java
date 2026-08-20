package code15_04;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Main {
	public static void main(String[] args) {
		Date now = new Date();
		Calendar c = Calendar.getInstance();
		c.setTime(now);
		int day = c.get(Calendar.DAY_OF_MONTH);
		int day100 = day + 100;
		
		c.set(Calendar.DAY_OF_MONTH,day100 );
		
		Date d = c.getTime();
		SimpleDateFormat f = new SimpleDateFormat("yyyy/MM/dd");
		String s = f.format(d);
		System.out.println(s);
	}
}