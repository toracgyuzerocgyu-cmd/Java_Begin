package code16_02;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		ArrayList<Hero> list = new ArrayList<Hero>();
		Hero h1 = new Hero("斎藤",3);
		Hero h2 = new Hero("鈴木",7);
		list.add(h1);
		list.add(h2);
		
		for(Hero name : list) {
			System.out.println(name.getName());
		}
	}
}
