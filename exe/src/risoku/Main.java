package risoku;

public class Main {
	public static void main(String[] args) {
		int mon;
		double per;
		int years;
		String re;

		do {
			System.out.println("預入金額を入力してください");
			mon = new java.util.Scanner(System.in).nextInt();

			System.out.println("年利を入力してください");
			per = new java.util.Scanner(System.in).nextDouble();

			System.out.println("預入年数を入力してください");
			years = new java.util.Scanner(System.in).nextInt();

			while(true) {
				System.out.println("計算しますか：y　最初からやり直す：r");
				re = new java.util.Scanner(System.in).nextLine();

				if(re.equals("y") || re.equals("r")) {
					break;
				}else {
					System.out.println("もう一度入力してください");
				}
			}

		}while(re.equals("r"));

		int risoku = (int)(mon * per * 0.01 * years);

		System.out.println(mon + "円を" + years + "年預入ると" + risoku + "円の利息になります");
	}
}
