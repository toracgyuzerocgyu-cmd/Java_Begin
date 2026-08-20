package bunki;

public class Main {
	public static void main(String[] args) {
		
		// 3-1
		/*
		int x = 5;
		int y = 4;
		
		if(x > y) {
			System.out.println("xはyより大きい。");
		}
		*/
		
		// 3-2
		/*
		int x = new java.util.Scanner(System.in).nextInt();
		int y = new java.util.Scanner(System.in).nextInt();
		
		System.out.println(Math.max(x, y));
		*/
		
		// 3-3
		/*
		int x = 5;
		int y = 5;
		
		if(x > y) {
			System.out.println("xはyより大きい");
		}else if(y > x){
			System.out.println("yはxより大きい");
		}
		*/
		
		// 3-4
		/*
		int x = 4;
		int y = 4;
		
		if(x > y) {
			System.out.println("xはyより大きい");
		}else if(y > x){
			System.out.println("yはxより大きい");
		}else if(x == y) {
			System.out.println("xとyは等しい");
		}
		*/
		
		// 3-5
		/*
		int s = 4;
		
		if (s % 2 == 1) {
			System.out.println("奇数です");
		}else {
			System.out.println("偶数です");
		}
		*/
		
		// 3-6
		/*
		int s = -5;
		
		if(s >= 0) {
			if(s % 2 == 0) {
				System.out.println("正の偶数");
			}else {
				System.out.println("正の奇数");
			}
		}else {
			if(s % 2 == 0) {
				System.out.println("負の偶数");
			}else {
				System.out.println("負の奇数");
			}
		}
		*/
		
		// 3-7
		/*
		int s = 55;
		
		// ケース1
		
		if(s >= 60) {
			System.out.println("合格");
		}else {
			System.out.println("不合格");
		}
		
		
		// ケース2
		
		if(s >= 80) {
			System.out.println("たいへんよくできました。");
		}else if(s >= 60){
			System.out.println("よくできました。");
		}else {
			System.out.println("ざんねんでした。");
		}
		
		
		// ケース3
		
		if(s >= 80) {
			System.out.println("優");
		}else if(s >= 70){
			System.out.println("良");
		}else if(s >= 60){
			System.out.println("可");
		}else {
			System.out.println("不可");
		}
		*/
		
		// 3-8
		/*
		int m = 60;
		int e = 60;
		
		if(m + e >= 130) {
			System.out.println("合格");
		}else if(m >= 60 && e >= 60) {
			System.out.println("合格");
		}else if(m + e >= 100) {
			if(m >= 90 || e >= 90) {
				System.out.println("合格");
			}
		}else {
			System.out.println("不合格");
		}
		*/
		
		// 3-9
		/*
		int d = new java.util.Random().nextInt(7);
		int t = new java.util.Random().nextInt(3);
		
		System.out.println(d);
		System.out.println(t);
		
		if(d == 0 || (t == 0 && (d == 2 || d == 5)) || (t == 1 && d == 6) || (t == 2 && (d == 3 || d == 6))) {
			System.out.println("休診");
		}else {
			System.out.println("開いてます");
		}
		*/
		
		// 3-10
		/*
		int x = 1;
		int y = 22;
		
		if((x < y) && (x % 2 == 0) && (y % 2 == 0)) {
			System.out.println("xはyより小さく、かつ、xとyは共に偶数である。");
		}
		
		if((x == y) && (x < 0 && y < 0)) {
			System.out.println("xとyは等しく、かつ、負の数である。");
		}
		if((x < y) || (x % 2 == 0)) {
			System.out.println("xはyより小さい、または、xは偶数である。");
		}
		if((x <= 10 || x >= 100) && (y >= 10 && y <= 100)) {
			System.out.println("xは10以下または100以上で、かつ、yは10以上かつ100以下である。");
		}
		if((x < y) && (x % 2 == 0) && (y % 2 == 0)) {
			System.out.println("xはyより小さく、かつ、xとyは共に偶数である。");
		}
		if(!(x < 0 && y < 0)) {
			System.out.println("xもyも負の数である、ではない。");
		}
		*/
		
		
	}
}
