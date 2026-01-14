package chapter07;

import javax.swing.JOptionPane;

public class FinalTest_01 {
	
	// 멤버변수 
	// final : 재선언 안됨 즉 읽기 전용 (상수)
	private static final int MAX = 3;

	public static void main(String[] args) {
		int num = 0;
		num = 1;
		
		// MAX = 5; 재선언 안됨 
		
		for (int i = 0; i < MAX; i++) {
			num = Integer.parseInt(JOptionPane.showInputDialog("값 입력"));
			if (num > MAX) {
				System.out.println("3보다 큽니다.");
			}
			else if (num == 3) {
				System.out.println("3입니다.");
			}
			else {
				System.out.println("3보다 작습니다.");
			}
			
		}

	}

}
