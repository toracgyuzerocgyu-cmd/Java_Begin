package code12_02;

public class Main {

	public static void main(String[] args) {
		Wizard w = new Wizard();
		Character c = w;
		Matango m = new Matango();
		c.name = "アサカ";
		c.attack(m);
	//	c.fireball(m);
		
		if(c instanceof Wizard w2) {
			w2.fireball(m);
		}
	}

}
