package code14_01;

public class Account {
	String accountNumber;
	int balance;
	
	public String toString() {
		return "\\" + this.balance + "（口座番号：" + this.accountNumber + "）";
	}
	
	public void comparison(String Number) {
		String correctionNumber = Number.trim();
		
		if(this.accountNumber.equals(correctionNumber)){
			System.out.println("等価です");
		}
	}
}
