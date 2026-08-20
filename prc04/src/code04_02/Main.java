package code04_02;

public class Main {

	public static void main(String[] args) {

		int[] moneyList = {121902, 8302, 55100};
		String[] names = {"山田", "高橋", "佐藤"};
		
		for(int i = 0; i < moneyList.length; i++) {
			System.out.println(names[i]);
			System.out.println(moneyList[i]);
		}
		
		for(int value : moneyList) {
			System.out.println(value);
		}
	}
}
