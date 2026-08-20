package code14_01;

public class Main {

	public static void main(String[] args) {
		Account a = new Account();
		a.accountNumber = "4649";
		a.balance = 1592;
		
		System.out.println(a);
		
		String number = new java.util.Scanner(System.in).nextLine();
		a.comparison(number);
	}

}
