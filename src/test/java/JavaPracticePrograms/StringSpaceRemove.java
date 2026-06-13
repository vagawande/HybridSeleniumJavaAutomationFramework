package JavaPracticePrograms;

public class StringSpaceRemove {

	public static void main(String[] args) {
		String test = "This is a String data";
		
		for(int i=0; i<test.length();i++) {
			if(test.charAt(i)==' ') {
				continue;
			}
			System.out.print(test.charAt(i));
		}
		
		
		String newString = test.replace(" ", "");
		System.out.println("New String is: "+newString);
	}

}
