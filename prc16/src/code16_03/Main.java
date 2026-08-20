package code16_03;
import java.util.HashMap;
import java.util.Map;

public class Main {
	public static void main(String[] args) {
		Map<Hero, Integer> list = new HashMap<Hero, Integer>();
		Hero h1 = new Hero("斎藤");
		Hero h2 = new Hero("鈴木");
		list.put(h1, 3);
		list.put(h2, 7);
		
		for(Hero key : list.keySet()) {
			int kill = list.get(key);
			System.out.println(key.getName() + "が倒した数=" + kill);
		}
	}
}
