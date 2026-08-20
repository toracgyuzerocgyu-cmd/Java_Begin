package hero_param;

public class Main {
	
	// 以下では勇者作成を行う
	public static void main(String[] args) {
		// 名前の入力
		System.out.println("名前を入力してください");
		String name = new java.util.Scanner(System.in).nextLine();
		
		/*
		// パラメータの設定
		int hp = new java.util.Random().nextInt(120 - 100 + 1) + 100;
		int mp = new java.util.Random().nextInt(30 - 20 + 1) + 20;
		int stg = new java.util.Random().nextInt(8 - 5 + 1) + 5;
		int mg = new java.util.Random().nextInt(6 - 3 + 1) + 3;
		*/
		
		// 勇者作成許可
		System.out.println("勇者を作成しますか？");
		String dummy = new java.util.Scanner(System.in).nextLine();
		
		// パラメータ表示
		System.out.println("なまえ：" + name);
		System.out.println(" H　P ：" + (new java.util.Random().nextInt(120 - 100 + 1) + 100));
		System.out.println(" M　P ：" + (new java.util.Random().nextInt(30 - 20 + 1) + 20));
		System.out.println("つよさ：" + (new java.util.Random().nextInt(8 - 5 + 1) + 5));
		System.out.println("まりょく：" +( new java.util.Random().nextInt(6 - 3 + 1) + 3));
	}

}
