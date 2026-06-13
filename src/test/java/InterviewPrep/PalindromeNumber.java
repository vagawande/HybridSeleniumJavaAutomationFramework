package InterviewPrep;

public class PalindromeNumber {
	public static void main(String[] args) {
		int n = 34293; 
		int rev = 0, a=n;
		
		while(n>0) {
			int temp = n%10;
			rev = rev*10+temp;
			n=n/10;
		}
		if(a==rev) {
			System.out.println("Number is Palindrome.");
		} else {
			System.out.println("Number is NOT a Palindrome.");
		}
	}

}
