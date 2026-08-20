package code04_04;

public class Main {
	public static void main(String[] args) {
		int[] numbers = {3, 4, 9};

		int answer = 0;

		for(;;) {
			System.out.println("1桁の数字を入力してください。");
			System.out.println("終了する場合はendと入力してください。");
			String input = new java.util.Scanner(System.in).nextLine();
			if(input.equals("end")) {
				break;
			}
			
			int num = Integer.parseInt(input);

			if(num == 0) {
				break;
			}else {
				for(int value : numbers) {
					if(value == num) {
						answer = 1;
						break;
					}
				}
			}
			
			if(answer == 1) {
				System.out.println("アタリ！");
				break;
			}else {
				System.out.println("ハズレ");
			}
		}


		/*
		int value;

		for(int i = 0; i < numbers.length; i++) {
			value = numbers[i];

			if(value == input) {
				System.out.println("アタリ！");
				break;
			}else if(i == numbers.length - 1) {
				System.out.println("ハズレ");
			}
		}
		 */

	}
}
