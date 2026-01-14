package chapter11;

class OutterRun{
	// 익명의 클래스
	Runnable getRunnable(int i) { // i final
		int num = 100; // final 
		 
		
		return new Runnable() {
			
			@Override
			public void run() {
				System.out.println(i);
				System.out.println(num);
				
			}
		};
	}
}

public class AnonyMousInnerMain_05 {

	public static void main(String[] args) {
		OutterRun out = new OutterRun();
		Runnable runner = out.getRunnable(10);
		
		runner.run();
	}

}
