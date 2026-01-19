package chapter16;

public class ExceptionMain_01 {

	public static void main(String[] args) {
		
		String[] sarr = {"soldesk", "developer", "course"};
		
		for (int i=0; i<sarr.length; i++) {
			try { // 정상 수행문
				System.out.println(sarr[i]);
			} catch (Exception e) {
				System.out.println("예외 발생");
				System.out.println(e.getMessage());
			}
			
			
		}
		
		
	}

}
