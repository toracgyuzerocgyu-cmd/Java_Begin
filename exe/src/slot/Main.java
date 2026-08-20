package slot;

public class Main {
	public static void main(String[] args) {
		// 初期設定
		System.out.println("所持金を設定してください");
		int pos = new java.util.Scanner(System.in).nextInt();
		
		do {
		// 続けるかどうか選択
		System.out.println("ただいまの所持金" + pos);
		System.out.println("掛け金を入力してください:終了は0");
		int pre = new java.util.Scanner(System.in).nextInt();
		
		if(pre == 0) {
			break;
		}
		
		// 残金設定
		pos = pos - pre;
		System.out.println(pos);
		
		// ルーレット作成
		int[] num = new int[3];
		
		for(int i = 0; i < num.length; i++) {
			num[i] = new java.util.Random().nextInt(10);
		}
		
		if(num[0] == num[1] && num[1] == num[2]) {
		// 当たった場合の処理
			System.out.println("--------");
			System.out.println("|" + num[0] + "|" + num[1] + "|" + num[2]);
			System.out.println("--------");
			System.out.println("当たり！" + 10 * pre);
		}else {
		// ハズレた場合の処理
		System.out.println("--------");
		System.out.println("|" + num[0] + "|" + num[1] + "|" + num[2]);
		System.out.println("--------");
		System.out.println("残金：" + pos); 
		}
		}while(pos != 0);
		
		System.out.println("ゲーム終了");
		System.out.println("払戻金"+ pos);
	}
}