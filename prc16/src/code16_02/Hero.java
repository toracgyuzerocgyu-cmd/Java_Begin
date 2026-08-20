package code16_02;

public class Hero {
	private String name;
	private int kill; // 16-3
	public Hero(String name, int kill) {
		this.name = name;
		this.kill = kill; // 16-3
	}
	public String getName() {return this.name;}
	public int getKill() {return this.kill;} // 16-3
}
