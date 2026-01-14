package chapter14.queue;

import java.util.LinkedList;
import java.util.Queue;

public class MessageMain_02 {

	public static void main(String[] args) {
		
		Queue<Message> msg = new LinkedList<Message>();
		
		Message lee = new Message("sendMail", "이명현");
		msg.offer(lee);
		msg.offer(new Message("sendSNS", "감명현"));
		msg.offer(new Message("sendText", "앙명현"));
		
		while (!msg.isEmpty()) {
			Message msg2 = msg.poll();// 출력 선입선출 FIFO
			switch (msg2.command){
			case "sendMail": {
				System.out.println(msg2.to+"에게 메일보내기");
				break;
			}
			case "sendSNS": {
				System.out.println(msg2.to+"에게 SNS보내기");
				break;
			}
			case "sendText": {
				System.out.println(msg2.to+"에게 문자보내기");
				break;
			}
			}	
		}
	}
}
