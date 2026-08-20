package password;

public class Main {
	public static void main(String[] args) {
		System.out.println("ログインチェックを行います。\nIDを入力してください。");
		String id = new java.util.Scanner(System.in).nextLine();
		String password = "java";
		
		for(int i = 0; i < 3; i++) {
			System.out.println("パスワードを入力してください。");
			String inPass = new java.util.Scanner(System.in).nextLine();
			
			if(inPass.equals(password)) {
				System.out.println("ログイン成功");
				return;
			}else {
				System.out.println("パスワードが違います");
			}
		}
		System.out.println("ログイン失敗");
	}
}
