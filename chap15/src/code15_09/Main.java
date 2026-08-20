package code15_09;

public class Main {
	public static void main(String[] args) {
		Hero[] heroes = {
				new Hero("minato", "hero", 280),
				new Hero("asaka", "witch", 32000),
				new Hero("sugawara","sage", 41000)
		} ;	
		System.out.println("■キャラクターの状態");
		for(Hero hero : heroes) {
			printStatus(hero);
		}
	}
	public static void printStatus(Hero hero) {
		final String FORMAT = "%-9s %-13s 所持金%,6d";
		String s = String.format(FORMAT, hero.getName(), hero.getJob(), hero.getGold());
		System.out.println(s);
	}
}
