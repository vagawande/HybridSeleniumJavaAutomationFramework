package Streams;

import java.util.Arrays;
import java.util.List;

public class Squares {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(3,4,6,2,4,8,7);
		l.stream().map(n->(n*n)).forEach(System.out::println);

	}

}
