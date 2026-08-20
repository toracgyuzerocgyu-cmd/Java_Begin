package code15_01;

public class Main {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder();
		for(int i = 1; i <= 100; i++){
		// 	sb.append(i + ","); ←これはせっかくのStringBuilderが意味なくなるのでダメ
			sb.append(i).append(",");
		}
		
		String s = sb.toString();
		String[] a = s.split(",");
		
		for(String number : a ) {
			System.out.println(number);
		}
	}
}
