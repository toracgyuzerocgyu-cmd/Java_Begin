package exe;

public class add_cal_0619 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		System.out.println("一つ目の数字を入力してください。");
		String f = new java.util.Scanner(System.in).nextLine();
		System.out.println("二つ目の数字を入力してください。");
		String s = new java.util.Scanner(System.in).nextLine();
		
		int fInt = Integer.parseInt(f);
		int sInt = Integer.parseInt(s);
		int a = fInt + sInt;
		
		System.out.println("表示しますか");
		String d = new java.util.Scanner(System.in).nextLine();
		System.out.println("こたえは" + a + "です");
	}

}
