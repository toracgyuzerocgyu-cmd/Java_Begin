package code17_01;
import java.io.FileWriter;

public class Main {
	public static void main(String[] args) {
		try {
			FileWriter fw = new FileWriter("data.txt");
			fw.write("Hello!");
			fw.close();
		}catch (Exception e) {
			System.out.println("エラーが発生しました。");
		}
	}
}
