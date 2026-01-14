package chapter07;

import java.util.Scanner;


public class BankMain_05 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		// 일산점 031-123-4567
		System.out.print("지점명을 입력하세요 ");
		String point = scan.next();
		System.out.print("지점 전화번호를 입력하세요 ");
		String tel = scan.next();
		
		Bank bank = new Bank(point, tel);
		
		System.out.print(point+ "지점의 퇴직연금의 이자를 입력하세요 : ");
		Bank.interest = scan.nextFloat();
		
		bank.getBank();
		System.out.println();
		
		System.out.print("지점명을 입력하세요 ");
		String point2 = scan.next();
		System.out.print("지점 전화번호를 입력하세요 ");
		String tel2 = scan.next();
		
		Bank bank2 = new Bank(point, tel);
		bank2.getBank();

	}

}
