package prc13;

public class Wizard {
	private int hp;
	private int mp;
	private String name;
	private Wand wand;
	
	Wand w = new Wand();
	
	public Wand getWand() {
		if(w == null) {
			throw new IllegalArgumentException("杖を装備してください");
		}
		return this.w;
	}
	
	public void setHp(int hp) {
		if(hp < 0) {
			this.hp = 0;
		}else {
			this.hp = hp;
		}
	}
	
	public void setMp(int mp) {
		if(mp < 0) {
			throw new IllegalArgumentException("MPは0以上にしてください");
		}else {
			this.mp = mp;
		}
	}
	
	public void heal(Hero h) {
		int basePoint = 10;
		int recovPoint = (int)(basePoint * this.wand.getPower());
		h.setHp(h.getHp() + recovPoint);
		System.out.println(h.getName() + "のHPを" + recovPoint + "回復した！");
	}
}
