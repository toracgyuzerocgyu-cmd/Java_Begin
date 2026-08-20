package kurikaesi;

public class Main {
	public static void main(String[] args) {
		
		// 4-1
		/*
		for(int i = 0; i < 10; i++) {
			System.out.println("SPAM");
		}
		*/
		
		// 4-2
		/*
		int t = 3;
		
		for(int i = 0; i < 9; i++) {
			System.out.println(t * (i + 1));
		}
		*/
		
		// 4-3
		/*
		int t = 1;
		
		for(int i = 0; i < 8; i++) {
			System.out.println(t *= 2);
		}
		*/
		
		// 4-4
		/*
		int s = 1;
		
		for(int i = 7; i > 0; i--) {
			s = i * s;
		}
		
		System.out.println(s);
		*/
		
		// 4-5
		/*
		int s = 0;
		
		for(int i = 0; i < 10; i++) {
			int n = new java.util.Scanner(System.in).nextInt();
			
			s = s + n;
		}
		
		System.out.println(s / 10);
		*/
		
		// 4-6
		/*
		int s;
		int l = 0;
		int w = 0;
		
		for(int i = 0; i < 10 ;i++) {
			s = new java.util.Scanner(System.in).nextInt();
			
			switch(s) {
			case 0 -> {
				l++;
			}
			case 1 -> {
				w++;
			}
			}
		}
		
		System.out.println("勝ち：" + w + " 負け：" + l);
		*/
		
		// 4-7
		/*
		int giantSum = 0;
		int tigerSum = 0;
		
		for(int i = 0; i < 9; i++) {
			System.out.print(i + "回表、巨人の得点は？ ");
			int giant = new java.util.Random().nextInt(6);
			System.out.println(giant);
			giantSum = giantSum + giant;
			
			System.out.print(i + "回裏、阪神の得点は？ ");
			int tiger = new java.util.Random().nextInt(6);
			System.out.println(tiger);
			tigerSum = tigerSum + tiger;
		}
		
		System.out.println("巨人：" + giantSum + "点、阪神：" + tigerSum + "点");
		
		if(giantSum > tigerSum) {
			System.out.println("巨人の勝ち");
		}else if(giantSum < tigerSum) {
			System.out.println("阪神の勝ち");
		}else {
			System.out.println("引き分け");
		}
		*/
		
		// 4-8
		/*
		int num;
		int max = 0;
		
		for(int i = 0; i < 10; i++) {
			num = new java.util.Random().nextInt(999999999);
			
			if(max < num) {
				max = num;
			}
		}
		
		System.out.println(max);
		*/
		
		// 4-8
		/*
		int max = 0;

		for(int i = 0; i < 10; i++) {
			System.out.println("正の整数を入力してください。");
			int num = new java.util.Scanner(System.in).nextInt();

			if(num > max) {
				max = num;
			}
		}
		System.out.println("最大値は " + max);
		*/
		
		// 4-9
		/*
		int min = 0;
		int max = 0;

		for(int i = 0; i < 10; i++) {
			System.out.println("整数を入力してください。");
			int num = new java.util.Scanner(System.in).nextInt();

			if(num > max) {
				max = num;
			}else if(num < min) {
				min = num;
			}
		}
		System.out.println("最小値は " + min);
		System.out.println("最大値は " + max);
		*/
		
		// 4-10
		/*
		System.out.println("個数を入力してください");
		int count = new java.util.Scanner(System.in).nextInt();
		
		for(int i = 0; i < count; i++) {
			System.out.println('*');
		}
		*/
	}
}
