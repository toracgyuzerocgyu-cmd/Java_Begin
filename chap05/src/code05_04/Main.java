package code05_04;

public class Main {
	public static void main(String[] args) {
		String[] name = {"湊", "朝香", "菅原"};
		
		System.out.println("メソッドを呼び出します");
		
		String v = new java.util.Scanner(System.in).nextLine();
		hello(v);
		
		/*for(String v : name) {
		hello(v);
		}*/
		
		System.out.println("メソッドの呼び出しが終わりました");	
	}
	
	
	public static void hello(String name) {
		System.out.println(name + "さん、こんにちは");
	}
}
