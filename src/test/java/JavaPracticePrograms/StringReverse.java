package JavaPracticePrograms;

public class StringReverse {
	
	public static void main(String[] args) {
		String test = "This is a String data";
		String reverseTest = "";
		//Method 1
		for (int i=test.length()-1;i>=0; i--) {
			reverseTest = reverseTest + test.charAt(i);
		}
		System.out.println("Reverse value of String is: "+ reverseTest);
		
		//Method 2
		StringBuilder str = new StringBuilder(test);
		System.out.println("Reverse value of String is: "+str.reverse());
				
	}

}
