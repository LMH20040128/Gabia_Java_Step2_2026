package chapter14.hashset;

import java.util.HashSet;
import java.util.Random;
import java.util.TreeSet;

public class LottohashMain {

	public static void main(String[] args) {
		// 중복 X 정렬 X
		HashSet<Integer> lotto =  new HashSet<Integer>();
		// 중복X 정렬 O
		// TreeSet<Integer> lotto =  new TreeSet<Integer>();
		
		while(true) {
			int v = new Random().nextInt(45)+1;
			
			lotto.add(v);
			
			if(lotto.size() >= 6) {
				break;
			}
		}
		System.out.println(lotto);
	}

}
