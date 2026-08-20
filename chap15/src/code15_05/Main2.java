package code15_05;

public class Main2 {
	public static void main(String[] args) {
		String s1 = "111-2222";
		String s2 = "1111-2222";
		
		if (s1.matches("[0-9]{3}-[0-9]{4}")) {
			System.out.println("s1は正しい郵便番号です");
		}
		if (s2.matches("\\d{3}-\\d{4}")) {
			System.out.println("s2は正しい郵便番号です");
		}
	}
}
