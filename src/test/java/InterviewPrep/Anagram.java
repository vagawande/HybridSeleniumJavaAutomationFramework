package InterviewPrep;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "dwell";
		String str2 = "ldwel";
		
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
		
		char charArr1[] = str1.toCharArray();
		char charArr2[] = str2.toCharArray();
		
		Arrays.sort(charArr1);
		Arrays.sort(charArr2);
		
		if(Arrays.equals(charArr1, charArr2)) {
			System.out.println("Both the string are Anagrams");
		} else {
			System.out.println("Strings are NOT Anagrams");
		}

	}

}
