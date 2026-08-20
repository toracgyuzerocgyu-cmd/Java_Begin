package prc12;

public class Main {

	public static void main(String[] args) {
		Y[] y = {
			new A(),
			new B()
		};
		
		for(Y yy : y) {
			yy.b();
		}
	}

}
