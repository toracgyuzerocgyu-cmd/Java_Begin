package code15_02;

public class Main {
	public static void main(String[] args) {
		String file = "readme.txt";
		String folder = "c:\\javadev";
		// String folder = "c:\\user\\";
		
		System.out.println(Directory(file, folder));
	}
	
	
	public static String Directory(String file, String folder) {
		
		String Directory = "";
		
		if(folder.endsWith("\\")) {
			Directory = folder + file;
		}else {
			Directory = folder + "\\" + file;
		}
		
		return Directory;
	}
}
