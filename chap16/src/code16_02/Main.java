package code16_02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<String>();
		names.add("湊");
		names.add("朝香");
		names.add("菅原");
		Iterator<String> it = names.iterator();
		while(it.hasNext()) {
			String e = it.next();
			System.out.println(e);
		}
		printList(names);
		List<String> names2 = new LinkedList<>(names);
		printList(names2);
	}
	public static void printList(List<String> list) {
		for(String s : list) {
			System.out.println(s);
		}
	}
}
