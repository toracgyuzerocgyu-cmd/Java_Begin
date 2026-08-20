package code10_01;

public class Main {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		Matango m = new Matango();
		Hero h = new Hero();
		h.attack(m);
		h.run();
		SuperHero sh = new SuperHero();
		sh.fly();
		sh.attack(m);
		sh.run();
	}

}
