package code03_01;

public class Main {
	public static void main(String[] args) {
		boolean tenki = new java.util.Random().nextBoolean();
		
		if (tenki == true) {
			System.out.println("洗濯をします");
			System.out.println("散歩にいきます");
		}else {
			System.out.println("映画を見ます");
		}
	}
}
