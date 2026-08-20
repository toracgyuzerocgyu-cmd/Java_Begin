package code04_09;

public class Main {
	public static void main(String[] main) {
		int[] scores = {20, 30, 40, 50, 80};
		System.out.print(scores[0]);
		
		for(int i = 0; i < (scores.length - 1); i++) {
			System.out.print("," + scores[i + 1]);
		}
	}
}
