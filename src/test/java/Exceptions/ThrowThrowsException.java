package Exceptions;

public class ThrowThrowsException {
	void checkAge(int age) throws Exception {
		if(age<18) {
			throw new Exception("Age must be >18.");
		}
		System.out.println("Eligible to vote.");
	}
	
	public static void main(String[] args) {
		ThrowThrowsException t = new ThrowThrowsException();
		try {
			t.checkAge(13);
		} catch (Exception e) {
			System.out.println("Exception occured: "+e);
		}
	}

}
