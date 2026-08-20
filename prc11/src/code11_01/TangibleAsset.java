package code11_01;

public abstract class TangibleAsset implements Asset, Thing{
	String name;
	int price;
	String color;
	double weight;
	String patent;
	
	public abstract String getName();
	public abstract int getPrice();
	public abstract String getColor();
	public abstract double getWeight();
	public abstract void setWeight(double weight);
	public abstract String getPatent();
}
