package InterviewPrep;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 34293; 
		int sum=0;
		
		while(n>0) {
			int temp = n%10;
			sum += temp;
			//a++ ->number of digits in the number
			n=n/10;
		}
		System.out.println(sum);
	}

}
