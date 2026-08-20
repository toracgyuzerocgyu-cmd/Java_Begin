package code17_10;

public class Main2 {
	public static void main(String[] args) {
		sub();
	}
	private static void sub() {
		subsub();
	}
	private static void subsub() {
		int x = 1 / 0;
	}
}
