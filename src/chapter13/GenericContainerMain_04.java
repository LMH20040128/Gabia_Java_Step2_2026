package chapter13;

public class GenericContainerMain_04 {

	public static void main(String[] args) {
		// 문자열 아이템을 저장하는객체 
		GenericContainer<String> stringConainer = new GenericContainer<String>(5);
		// 정수형 아이템을 저장하는객체 
		GenericContainer<Integer> integerConainer = new GenericContainer<Integer>(5);
		// 실수형 아이템을 저장하는객체 
		GenericContainer<Double> doubleConainer = new GenericContainer<Double>(5);
		
		stringConainer.addItem("Apple");
		stringConainer.addItem("Banana");
		stringConainer.addItem("Cherry");
		
		integerConainer.addItem(1);
		integerConainer.addItem(2);
		integerConainer.addItem(3);
		
		doubleConainer.addItem(1.0);
		doubleConainer.addItem(2.0);
		doubleConainer.addItem(3.0);
		
		stringConainer.printitems();
		integerConainer.printitems();
		doubleConainer.printitems();
		
		Integer[] intArray = { 1, 2, 3, 4, 5 };
		System.out.println("Sum of int array : " + integerConainer.sum(intArray));
		
		Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4, 5.5 };
		System.out.println("Sum of double array : " + doubleConainer.sum(doubleArray));
		
		// 타입제한으로 사용 불가능 증명 
		// String[] stringArray = {"1","2","3","4","5" };
		// System.out.println("Sum of string array : " + stringConainer.sum(stringArray));
	}

}
