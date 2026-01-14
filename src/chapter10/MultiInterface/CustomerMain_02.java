package chapter10.MultiInterface;

public class CustomerMain_02 {

	public static void main(String[] args) {

		Customer cus = new Customer();
		System.out.println("-----Buy-----");
		Buy buyer = cus;
		buyer.buy();
		buyer.order();

		System.out.println("-----Sell-----");
		Sell seller = cus;
		seller.sell();
		seller.sellorder();
		seller.order();
		// seller 부모 | Customer 자식
		if (seller instanceof Customer) {
			Customer customer2 = (Customer) seller;
			System.out.println("-------Down Chasting-------");
			customer2.buy();
			customer2.sell();
			customer2.sellorder();
			customer2.order();
		} // if

	}

}
