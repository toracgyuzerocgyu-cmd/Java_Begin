package code05_11;

public class Main {
	public static void add(int x, int y) {
	//	return x + y;
		System.out.println(x + " + " + y + " = " + (x + y));
	}
	public static void add(int x, int y, int z) {
	//	return x + y + z;
		System.out.println(x + " + " + y + " + " + z + " = " + (x + y + z));
	}
	public static void main(String[] args) {
		/*
		System.out.println("10 + 20 = " + add(10, 20));
		System.out.println("10 + 20 + 30 = " + add(10, 20, 30));
		*/
		
		add(10, 20);
		add(10, 20, 30);
	}
}
