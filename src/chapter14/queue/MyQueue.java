package chapter14.queue;

import java.util.ArrayList;
import java.util.List;


public class MyQueue {
	private String a;
	
	List<String> list = new ArrayList<String>();

	
	public void enQueue(String a) {
		list.add(a);
	}
	
	public String deQueue() {	
		int len = list.size();
		
		if (len == 0) {
			System.out.println("큐가 빔");
			return null;
		}
		return list.remove(0);
	}

	@Override
	public String toString() {
		return list.toString();
	}
}
