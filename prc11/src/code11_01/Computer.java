package code11_01;

public class Computer extends TangibleAsset{
	String makerName;
	
	//コンストラクタ
	public Computer(String name, int price, String color, String makername, String patent) {
		this.name = name;
		this.price = price;
		this.color = color;
		this.makerName = makername;
		this.patent = patent;
	}
	
	public String getName() {
		return this.name;
	}
	public int getPrice() {
		return this.price;

	}
	public String getColor() {
		return this.color;
	}
	public String getMakerName() {
		return this.makerName;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public double getWeight() {
		return this.weight;
	}
	public String getPatent() {
		return this.patent;
	}
}
