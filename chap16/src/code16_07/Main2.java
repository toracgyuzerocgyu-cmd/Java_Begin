package code16_07;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main2 {
	public static void main(String[] args) {
		Map<String, ArrayList<String>> prefs = new HashMap<String, ArrayList<String>>();
		
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("切子");
		list1.add("佃煮");
		list1.add("寿司");
		list1.add("のり");
		prefs.put("東京都", list1);
		ArrayList<String> list2 = new ArrayList<>();
		list2.add("織物");
		list2.add("人形");
		list2.add("漬物");
		list2.add("陶器");
		prefs.put("京都府", list2);
		//拡張forで全部のデータを取り出す
		for(String key : prefs.keySet()) {
			System.out.print(key + "の特産品は、");
			for(String food : prefs.get(key)) {
				System.out.print(food + ",");
			}
			System.out.print("です。");
			System.out.println();
		}
	}
}
