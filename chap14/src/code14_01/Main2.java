package code14_01;

public class Main2 {

	public static void main(String[] args) {
		Object o1 = new Empty();
		Object o2 = new Hero();
		Object o3 = "こんにちは";
		printAnything(o3);
	}
	public static void printAnything(Object o) {
		System.out.println(o.toString());
	}
}

class Hero{
	
}
