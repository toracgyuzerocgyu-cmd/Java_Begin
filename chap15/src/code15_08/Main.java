package code15_08;

public class Main {
	public static void main(String[] args) {
		String s = "abc,def:ghi";
		String w = s.replaceAll("[beh]", "X");
		System.out.println(w);
		
		String.format("%d日で%sわかる%s入門", 3, "スッキリ", "Java");
	}
}
