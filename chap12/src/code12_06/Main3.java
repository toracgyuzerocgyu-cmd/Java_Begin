package code12_06;

public class Main3 {
	public static void main(String[] args) {
		Hero h = new Hero();
		/*
		Matango m = new Matango();
		Goblin g = new Goblin();
		
		h.attack(m);
		h.attack(g);
		*/
		
		Monster[] mon = {
			new Matango(),
			new Goblin()
		};
		for(Monster m : mon) {
			h.attack(m);
			m.run();
		}
	}
}
