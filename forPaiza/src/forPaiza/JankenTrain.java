package forPaiza;

public class JankenTrain {
	public static void main(String[] args) {

		int students = 4;
		int battles = 2;

		String[] winners = {"1", "3"};
		String[] losers = {"2", "4"};

		// ---------------------------------------------------------
		
		int length = 0;
		String length_memory = "";
		String winner = "";
		
		for(int i = 0; i < battles; i++) {
			for(int j = 0; j < battles; j++) {
				winner = winners[i] + winner;
			}
			if(winner.length() > length) {
				length = winner.length();
				length_memory = winners[i];
			}else if(winner.length() == length) {
				System.out.println(length_memory);
				length_memory = winners[i];
			}
		}
		
		System.out.println(length_memory);
	}
}
