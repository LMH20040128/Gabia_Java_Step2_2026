package chapter09;

public class ComputerMain {

	public static void main(String[] args) {
		
		// 추상 클래스는 객체를 만들수 있음 
		// Computer c1 = new Computer(); // 추상메서드 2개있음 
		// Computer c2 = new NoteBook(); // 추상 메서드 2개중 1개 정의 
		
		Computer c3 = new DeskTop();
		
		c3.display();// DeskTop 클래스에서 정의한 display 메서드가 나옴 
		c3.typing();// DeskTop 클래스에서 정의한 typing 메서드가 나옴 
		
		Computer c4 = new MyNoteBook();
		
		c4.display(); // NoteBook 클래스에서 정의한 display 메서드가 나옴 
		c4.typing(); // MyNoteBook 클래스에 있는 typing 메서드가 나옴 

	}

}
