package code05_05_01;

public class Main {
	public static void main(String[] args) {		
		hello("minato",22);
		hello("asaka",24);
		hello("sugawara",31);
	}
	public static void hello(String name, int age) {
		System.out.println(age + "歳の" + name + "さん、こんにちは");
	}
}
