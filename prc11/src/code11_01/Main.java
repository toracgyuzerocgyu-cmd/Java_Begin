package code11_01;

public class Main {

	public static void main(String[] args) {
		Computer pc = new Computer("A",100000,"red","fujitsu","yes");
		Book dic = new Book("B",1000,"blue","aaaaaa","no");
		
		pc.setWeight(1000);
		dic.setWeight(100);
		
		System.out.println(pc.name + pc.price + pc.color + pc.makerName + pc.weight + pc.patent);
		System.out.println(dic.name	+ dic.price + dic.color + dic.isbn + dic.weight + dic.patent);
	}

}
