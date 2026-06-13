package InterviewPrep;

public class PalindromeString {
	
	public static void main(String[] args) {
		String s = "dad";
		String reverseString = "";
		for (int i=s.length()-1;i>=0; i--) {
			reverseString = reverseString + s.charAt(i);
		}
		if(s.equals(reverseString)) {
			System.out.println("This string is a Palindrome.");
		} else {
			System.out.println("This string is not a Palindrome.");
		}
		
	}

}
