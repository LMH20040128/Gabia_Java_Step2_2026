package chapter10.MultiInterface;

public class Inter_MenuMain_03 implements Inter_Menu3{

	public static void main(String[] args) {
		// 자식 
		Inter_MenuMain_03 im = new Inter_MenuMain_03();
		// 부모(Inter_Menu3) = 자식 (Inter_MenuMain_03)
		Inter_Menu1 im1 = im; // 업케스팅
		Inter_Menu2 im2 = im; // 업케스팅
		Inter_Menu3 im3 = im; // 업케스팅
		System.out.println("----Inter_Menu1----");
		System.out.println(im1.jajang());
		System.out.println(im1.jjambbong());
		im1.show();
		
		System.out.println("----Inter_Menu2----");
		System.out.println(im2.tangsuyuck());
		
		System.out.println("----Inter_Menu3----");
		System.out.println(im3.boggembab());
		
		
		
		
		
		

	}

	@Override
	public String jajang() {
		return "둘이먹다 둘다죽는 짜장면";
	}

	@Override
	public String jjambbong() {
		return "짬뽕";
	}

	@Override
	public String tangsuyuck() {
		return "비둘기 탕수육";
	}

	@Override
	public String boggembab() {
		return "볶음밥";
	}

}
