package JavaPracticePrograms;

public class StringWordReverse {
	
	public static void main(String[] args) {
		String test = "This is a String data";
		String wordsArr[] = test.split(" ");
		
		for (int i = wordsArr.length - 1; i>=0; i--) {
			System.out.print(wordsArr[i] + " ");
		}
		System.out.println();
		
		for (int i = 0; i< wordsArr.length; i++) {
			for(int j=wordsArr[i].length() - 1; j>=0; j--) {
				System.out.print(wordsArr[i].charAt(j));
			}
			System.out.print(" ");
		}
	}

}
