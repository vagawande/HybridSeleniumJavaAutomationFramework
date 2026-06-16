package Streams;

import java.util.Arrays;
import java.util.List;

public class SumOfArray {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(3,4,6,2,4,8,7);
		int sum = l.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum);
	}

}
