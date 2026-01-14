package chapter08;

public class InheritenceMain {

	public static void main(String[] args) {
		
		StrawBerry obj = new StrawBerry();
		
		obj.Set1("Berry", "여름");
		obj.Set2("딸기", "특상");
		obj.Set3("빨강", 25000);
		obj.Disp1();
		System.out.println("---------------------");
		obj.Disp2();
		System.out.println("---------------------");
		obj.Disp3();
		System.out.println("---------------------");
		

	}

}
