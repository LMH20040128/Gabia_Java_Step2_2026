package chapter19;

class Counter {
	
	private int count = 0;
	
	// synchronized : 공유자원에 대해 한 번에 하나의 스레드만 접근하게 함
	public void increment() {
		count++;
	}

	public int getCount() {
		return count;
	}
	
	
}

public class Thread_04 {

	public static void main(String[] args) {
		
		Counter cnt = new Counter();
		
		Runnable task = () -> {
			for(int i=0; i<1000; i++) {
				cnt.increment();	
				
			}
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		
		try {
			t1.join(); // t1 이 끝날때 까지 기다림 
			t2.join();
		} catch (Exception e) {
			e.printStackTrace(); 
		}
		
		System.out.println(cnt.getCount());

	}

}
