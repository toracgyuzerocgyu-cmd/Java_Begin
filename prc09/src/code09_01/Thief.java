package code09_01;

public class Thief {
	String name;
	int hp;
	int mp;
	
	public Thief(String name, int hp, int mp) {
		this.name = name;
		this.hp = hp;
		this.mp = mp;
	}
	
	public Thief(String name, int hp) {
		this(name, hp, 5);
	}
	
	public Thief(String name) {
		this(name, 40);
	}
}

// 9-2

// ↓ハズレです　基本型は値渡し、参照型は参照渡し、の違い
/* 
   baseHp:35
 
   baseHp:35

   11行目はbaseHp変数の値を直接読み込んでいるが、
   13行目はtという変数が参照しているインスタンスの値を読み込んでいるから。
*/