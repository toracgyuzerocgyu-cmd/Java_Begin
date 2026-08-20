package code15_ex;

public class Main {

	public static void main(String[] args) {
		//市の名前を取り出して答えてください。
		String[] prefs = {
				"千葉県千葉市美浜区",
				"神奈川県相模原市南区",
				"埼玉県富士見市上沢"
		};
		
		for(int i = 0; i < prefs.length; i++) {
			System.out.println(prefs[i].substring((prefs[i].indexOf("県") + 1), (prefs[i].lastIndexOf("市") + 1)));
		}

	}

}
