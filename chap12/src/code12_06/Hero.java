package code12_06;

public class Hero extends Character {
	public void attack(Monster m) {
		System.out.println(this.name + "は10ポイントのダメージをあたえた！");
		m.hp -= 10;
	}
}
