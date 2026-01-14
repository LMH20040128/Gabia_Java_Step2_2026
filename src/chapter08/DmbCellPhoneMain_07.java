package chapter08;

public class DmbCellPhoneMain_07 {

	public static void main(String[] args) {
		
		DmbCellPhone dmb = new DmbCellPhone(11, "자바폰", "블랙");
		
		// 상속받은 필드 
		System.out.println("모델" + dmb.model);
		System.out.println("색상" + dmb.color);
		// 자식클래스 필드 
		System.out.println("채널" + dmb.channel);
		
		// 전화통화 구현 
		dmb.powerOn();
		dmb.bell();
		System.out.println(dmb.model+"으로 온 전화를 받습니다.");
		dmb.sendVoice("안녕 너 어디야");
		dmb.receiveVoice("난 솔데스크");
		dmb.sendVoice("잘가");
		dmb.receiveVoice("너도");
		dmb.powerOff();
		
		dmb.turnOnDmb();
		dmb.turnOffDmb();
		
		
	
		

	}

}
