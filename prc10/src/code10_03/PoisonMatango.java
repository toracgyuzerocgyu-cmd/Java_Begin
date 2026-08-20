package code10_03;

public class PoisonMatango extends Matango{
	public PoisonMatango(char suffix){
		super(suffix);
	}
	int p = 5;

	public void attack(Hero h) {
		super.attack(h);
		int oldHp;
		for(int i = 5; i > 0; i--) {
			System.out.println("さらに毒の胞子をばらまいた！");
			oldHp = h.hp;
			h.hp = h.hp / 5 * 4;
			System.out.println(h.hp - oldHp + "ポイントのダメージ！");
		}
	}
}
