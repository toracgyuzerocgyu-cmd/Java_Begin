package code03_06_01;

public class Main {
	public static void main(String[] args) {
		System.out.println("あなたの運勢を占います");
		int fortune = new java.util.Random().nextInt(3) + 1;
		String s = switch (fortune) {
			case 1 -> "大吉";
			case 2 -> "中吉";
			case 3 -> "吉";
			default -> "凶";
		};
		
		System.out.println("運勢は" + s);
		
		int age = new java.util.Random().nextInt(99);
		String stg = age >= 18 ? "成人" : "未成年";
		
		System.out.println("あなたは" + stg);
	}
}
