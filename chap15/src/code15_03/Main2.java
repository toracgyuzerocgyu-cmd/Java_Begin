package code15_03;

public class Main2 {

	public static void main(String[] args) {
		String s1 = "Apple";
		System.out.println(s1.toLowerCase());
		System.out.println(s1.toUpperCase());
		
		String s2 = "	Java and JavaScript	";
		System.out.println("[" + s2.trim() + "]");
		
		String s3 = "This is a pen";
		System.out.println(s3.replace("pen", "note"));
		System.out.println(s3.replace("is", "at"));
		System.out.println(s3.replace(" ", ""));

	}

}
