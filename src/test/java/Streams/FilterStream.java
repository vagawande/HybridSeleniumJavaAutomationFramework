package Streams;

import java.util.Arrays;
import java.util.List;

public class FilterStream {
	
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(3,4,6,2,4,8,7);
		l.stream().filter(n->(n%2)==0).forEach(System.out::println);
	}

}
