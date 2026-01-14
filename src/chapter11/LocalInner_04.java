package chapter11;

class Outter{
	
	// 외부 클래스 멤버 변수 
	int outNum = 100;
	static int sNum = 200;
	
	// class(X) 익명의 클래스  
 	Runnable getRunnable(int i) { // int i final // 재정의 불가 
		int num = 100; // final
		
 		class MyRunnable implements Runnable{
 			
 			int localNum = 10;

			@Override
			public void run() {
				// num = 200; final 
				// i = 100; final
				System.out.println("num = "+ num);
				System.out.println("localNum = "+ localNum);
				System.out.println("(외부)outNum = "+ outNum);
				System.out.println("(외부 MateSpace)sNum = "+ sNum); 	
			}
 		}
		return new MyRunnable();
	}
}

public class LocalInner_04 {
	public static void main(String[] args) {
		Outter outter = new Outter();
		Runnable runner = outter.getRunnable(20);
		
		runner.run();
	}
}
