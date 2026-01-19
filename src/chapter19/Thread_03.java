package chapter19;

class myThread extends Thread{

	@Override
	public void run() {
		for(int i=0; i<5; i++) {
			
			System.out.println("Thread " + Thread.currentThread().getName()+": " + i);
			try {
				Thread.sleep(500); // 0.5초 
			} catch (Exception e) {
				e.printStackTrace();
			}
	
		}
	}
	
	
}

public class Thread_03 {

	public static void main(String[] args) {
		
		myThread t1 = new myThread(); 
		myThread t2 = new myThread(); 
		
		t1.start(); // Thread.currentThread().getName() -> Thread-0
		t2.start();// Thread.currentThread().getName() -> Thread-1
		
	}

}
