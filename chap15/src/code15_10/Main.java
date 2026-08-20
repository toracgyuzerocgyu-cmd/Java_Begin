package code15_10;
import java.util.Date;

public class Main {
	public static void main(String[] args) {
		long start = System.currentTimeMillis();
		String s = "";
		for(int i = 0; i < 10000; i++) {
			s += "Java";
		}
		System.out.println(s);
		long end = System.currentTimeMillis();
		System.out.println("処理にかかった時間は…" + (end - start) + "ミリ秒でした");
		Date d = new Date(System.currentTimeMillis());
		System.out.println(d);
	}
}
