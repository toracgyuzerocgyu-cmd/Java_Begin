package code12_06;

public class Thief extends Character {
	public void attack(Monster m) {
		System.out.println(this.name + "は5ポイントのダメージをあたえた！");
		m.hp -= 10;
	}
}
