package code04_11;

public class Main {
	public static void main(String[] main) {
		int[] scores = {10, 20, 30, 40, 50, 80};
		int count = 0;
		
		/*
		for(int i = 0; i < scores.length; i++) {
			if(scores[i] >= 50) {
				count++;
			}
		}
		*/
		
		for (int value : scores) {
			if(value >= 50) {
				count++;
			}
		}
		
		System.out.println("50点以上の科目の数は：" + count);
	}
}
