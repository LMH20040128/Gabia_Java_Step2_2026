package chapter08;

import java.util.Scanner;

public class VegetableMain_02 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Paprika obj = new Paprika();
		
		
		obj.Set1("여름", "가을", "부모 파프리카");
		obj.Set2("노랑", 25000, "자식 파프리카");
		
		obj.Disp1();
		obj.Disp2();
	}

}
