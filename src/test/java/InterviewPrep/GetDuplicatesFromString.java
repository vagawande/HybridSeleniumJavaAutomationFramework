package InterviewPrep;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


public class GetDuplicatesFromString {
	public static void main(String args[]) {
		String s = "automationa";
		List<Character> duplicates = new ArrayList<Character>();
		Set<Character> unique = new LinkedHashSet<Character>();
		for(char ch: s.toCharArray()) {
			if(!unique.add(ch)) {
				duplicates.add(ch);
			}
		}
		System.out.println(duplicates);
	}

}
