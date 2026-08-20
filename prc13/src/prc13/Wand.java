package prc13;

public class Wand {
	private String name;
	private double power;
	
	public void setName(String name) {
		if(name.length() < 3) {
			throw new IllegalArgumentException("名前は3文字以上にしてください");
		}
		this.name = name;
	}
	public void setPower(double power) {
		if(power < 0.5 || power > 100) {
			throw new IllegalArgumentException("0.5以上100未満にしてください");
		}
		this.power = power;
	}
	public String getName() {
		return this.name;
	}
	public double getPower() {
		return this.power;
	}
}