package method;

public class Main {
	/*
	// 6-1
	public static void main(String[] args) {
		int num = 33;
		System.out.println(num + "の2乗は" + square(num));
	}
	public static int square(int num) {
		return num*num;
	}
	 */

	// 6-2
	/*
	public static void main(String[] args) {
		int num1 = 33;
		int num2 = 23;
		System.out.println(num1 + " と " + num2 + " の平均は " + average(num1, num2));
	}
	public static int average(int x, int y) {
		return (x + y) / 2;
	}
	 */

	// 6-3
	/*
	public static void main(String[] args) {
		int x = 33;
		int y = 99;
		int z = 99999;
		System.out.println("xとyで大きいのは " + numMax(x, y));
		System.out.println("xとyとzで大きいのは " + numMax(x, y, z));
	}

	public static int numMax(int x, int y) {
		int ans = 0;
		if(x > y) {
			ans = x;
		}else if(x < y) {
			ans = y;
		}
		
		return ans;
	}

	public static int numMax(int x, int y, int z) {
		int ans = 0;
		if(x > y) {
			if(x > z) {
				ans = x;				
			}else if(x < z) {
				ans = z;
			}
		}else if(x < y) {
			if(y > z) {
				ans = y;				
			}else if(y < z) {
				ans = z;
			}
		}
		return ans;
	}
	*/
	
	// 6-4
	/*
	public static void main(String[] args) {
		triangle(3);
		System.out.println();
		triangle(4);
		System.out.println();
		triangle(5);
		System.out.println();
	}

	public static void triangle(int size) {
		for(int i = 1; i <= size; i++) {
			for(int j = i; j > 0; j--) {
				System.out.print("$");
			}
			System.out.println();
		}
	}
	*/
	
	// 6-5
	/*
	public static void main(String[] args) {
		triangle(3, '$');
		System.out.println();
		triangle(4, '@');
		System.out.println();
		triangle(5, '&');
		System.out.println();
	}

	public static void triangle(int size, char str) {
		for(int i = 1; i <= size; i++) {
			for(int j = i; j > 0; j--) {
				System.out.print(str);
			}
			System.out.println();
		}
	}
	*/
	
	// 6-6
	/*
	public static void main(String[] args) {
		int num = 3;
		System.out.println(num + "の段");
		kuku(num);
	}
	public static void kuku(int num) {
		for(int i = 0; i < 9; i++) {
			System.out.println(num + " × " + (i + 1) + " = " + (num * (i + 1)));
		}
	}
	*/
}