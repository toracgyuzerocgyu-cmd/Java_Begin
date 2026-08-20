package code11_01;

public class Book extends TangibleAsset{
	String isbn;
	
	//コンストラクタ
	public Book(String name, int price, String color, String isbn, String patent) {
		this.name = name;
		this.price = price;
		this.color = color;
		this.isbn = isbn;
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
	public String getIsbn() {
		return this.isbn;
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
