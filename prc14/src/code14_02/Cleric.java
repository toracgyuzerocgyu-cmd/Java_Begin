package code14_02;

public class Cleric {
	String name;
	int hp = 50;
	static final int MAX_HP = 50;
	int mp = 10;
	static final int MAX_MP = 10;
	
	public void selfAid() {
		this.mp -= 5;
		this.hp = this.MAX_HP;
		
	}
	
	public int pray(int sec) {
		int correction = new java.util.Random().nextInt(3);
		int oldMp = this.mp;
		
		this.mp = this.mp + sec + correction;
		
		if(this.mp > this.MAX_MP) {
			this.mp = this.MAX_MP;
		}
		
		return this.mp - oldMp;
	}
}
