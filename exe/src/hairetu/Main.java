package hairetu;

public class Main {
	public static void main(String[] args) {
		
		// 5-1
		/*
		int num;
		int[] ten = new int[10];
				
		for(int i = 0; i < 10; i++) {
			num = new java.util.Random().nextInt(10) + 1;
			ten[i] = num;
			System.out.print(ten[i] * 2 + " ");
		}
		*/
		
		// 5-2
		/*
		int num;
		int[] ten = new int[10];
				
		for(int i = 0; i < 10; i++) {
			num = new java.util.Random().nextInt(10) + 1;
			ten[i] = num;
		}
		for(int j = 9; j >= 0; j-- ) {
			System.out.print(ten[j]);
		}
		*/
		
		// 5-3
		/*
		int num;
		int[] ten = new int[10];
				
		for(int i = 0; i < 10; i++) {
			num = new java.util.Random().nextInt(100) + 1;
			ten[i] = num;
		}
		
		System.out.print("偶数：");
		
		for(int i = 0; i < 10; i++) {
			if(ten[i] % 2 == 0) {
				System.out.print(ten[i] + " ");
			}
		}
		
		System.out.println();
		
		System.out.print("奇数：");
		
		for(int i = 0; i < 10; i++) {
			if(ten[i] % 2 == 1) {
				System.out.print(ten[i] + " ");
			}
		}
		 */
		
		// 5-4
		/*
		int sum = 0;
		int[] num = new int[10];

		for(int i = 0; i < 10; i++) {
			int input = new java.util.Scanner(System.in).nextInt();
			num[i] = input;

			sum = sum + input;
			if(sum > 100) {
				break;
			}
		}

		for(int output : num) {
			if(output != 0) {
				System.out.print(output + " ");
			}
		}
		*/
		
		// 5-5
		/*
		// int value = new java.util.Scanner(System.in).nextInt();
		
		int binary[] = new int[16];
		
		for(int i = 0; i < 16; i++) {
			binary[i] = new java.util.Random().nextInt(2);
		}
		
		for(int i = 0; i < 16; i++) {
			System.out.print(binary[i]);
		}
		*/
	}
}
