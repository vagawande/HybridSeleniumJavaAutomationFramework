package Exceptions;

public class VoterEligibility {
	
	void checkAge(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("Age must be >18.");
		}
		System.out.println("Eligible to vote.");
	}


	public static void main(String[] args) {
		VoterEligibility t = new VoterEligibility();
		t.checkAge(13);
		// TODO Auto-generated method stub

	}

}
