package chapter11;

public class StaticInner_03 {
	int a = 10; // stack 영역 
	private int b = 100; // class 내부에서 사용가능 
	static int c = 200; // Mataspace 영역 
	
	// 생성 
	
	// 메서드 
	
	// 내부 클래스 // Mataspace 영역 
	static class Inner{
		// 필드 
		static int d = 1000;
		public void printData() {
			System.out.println("Mataspace 영역이 아니므로 사용불가능 : a "); 
			System.out.println("Mataspace 영역이 아니므로 사용불가능 : b ");
			System.out.println("Mataspace 영역이므로 사용 가능 :  "+ c); // 참조하는 영역이 static이여서 사용 가능 
			System.out.println("Mataspace 영역이므로 사용 가능 :  "+ d);
		}
		
	}
	public static void main(String[] args) {
		
		Inner inner = new Inner();
		
		inner.printData();
		
	}
}
