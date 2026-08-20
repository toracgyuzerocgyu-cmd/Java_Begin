package code05_04;

public class Main {
	public static void main(String[] main) {
		System.out.println(calcTriangleArea(10, 5));
		System.out.println(calcCircleArea(5));
	}
	public static double calcTriangleArea(double bottom, double height) {
		return bottom * height / 2;
	}
	public static double calcCircleArea(double radius) {
		return radius * radius * 3.14;
	}
}
