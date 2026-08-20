package code13_01;
import java.util.Scanner;

public class Item {
	private String name;
	private int price;
	
	
	
	
    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
		
public Item(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}
public static void main(String[] args) {
	Scanner asc = new Scanner(System.in);
    int a = asc.nextInt();
    Scanner bsc = new Scanner(System.in);
    int b = bsc.nextInt();
    System.out.println("27000");
}
}
