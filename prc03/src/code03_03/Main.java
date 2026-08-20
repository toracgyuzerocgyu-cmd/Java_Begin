package code03_03;

public class Main {
	public static void main(String[] main) {
		int isHungry = new java.util.Random().nextInt(2);
		String food = "回鍋肉";
		
		System.out.println("こんにちは");
		
		if (isHungry == 0) {
			System.out.println("お腹がいっぱいです");
		}else {
			System.out.println("はらぺこです");
			System.out.println(food + "をいただきます");
			System.out.println("ごちそうさまでした");
		}
	}
}
