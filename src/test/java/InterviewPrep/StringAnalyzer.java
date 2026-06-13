package InterviewPrep;

public class StringAnalyzer {
	
	public static void main(String[] args) {
		String s = "Automation@#$@2367";
		char[] a = s.toCharArray();
		String digit = "", alphabet="", specialChar= "";
		int sum = 0;
		for(char i:a) {
			if(Character.isDigit(i)) {
				digit+=i;
				sum += Character.getNumericValue(i);
			} else if(Character.isAlphabetic(i)) {
				alphabet+=i;
			} else {
				specialChar+=i;
			}
		}
		System.out.println("Digits: "+digit);
		System.out.println("Alphabets: "+alphabet);
		System.out.println("Special Character: "+specialChar);
		System.out.println("Sum of digits: "+sum);
	}

}
