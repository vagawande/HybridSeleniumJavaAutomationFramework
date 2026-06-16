package Streams;

public class SumOfDigitsInStringUsingStream {

	public static void main(String[] args) {
		String s = "Automation34$34$5";
		int sum = s.chars().filter(Character::isDigit).map(Character::getNumericValue).sum();
		System.out.println(sum);
	}

}
