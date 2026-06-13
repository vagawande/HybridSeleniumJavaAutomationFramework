package InterviewPrep;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "automation";
		Set<Character> set = new LinkedHashSet<Character>();
		for(char ch: s.toCharArray()) {
			set.add(ch);
		}
		
		String finalString="";
		for(char ch:set) {
			finalString = finalString +ch;
		}
		
		System.out.println(finalString);
	}

}
