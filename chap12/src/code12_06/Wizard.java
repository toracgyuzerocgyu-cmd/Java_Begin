package code12_06;

public class Wizard extends Character{
	public void attack(Monster m) {
		System.out.println(this.name + "は3ポイントのダメージをあたえた！");
		m.hp -= 3;
	}
}
