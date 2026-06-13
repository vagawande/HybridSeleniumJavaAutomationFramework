package InterviewPrep;

public class ArmstrongNumber {
	
	public static void main(String[] args) {
		int num = 232;
		int sum = 0;
		int originalNum = num;
		
		while(num>0) {
			int temp = num%10;
			sum += (temp*temp*temp);
			num=num/10;
		}
		
		if(sum==originalNum) {
			System.out.println("Armstrong number"); 
		} else {
			System.out.println("NOT an Armstrong number");
		}
	}

}
