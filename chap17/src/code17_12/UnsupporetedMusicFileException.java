package code17_12;

public class UnsupporetedMusicFileException extends Exception{
	// エラーメッセージを受け取るコンストラクタ
	public UnsupporetedMusicFileException(String msg) {
		super(msg);
	}
}
