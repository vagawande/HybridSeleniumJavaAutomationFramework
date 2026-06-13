package JavaPracticePrograms;

public class NonRepeatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "automation";
		
		for (int i = 0; i < s.length(); i++) {
            if(s.indexOf(s.charAt(i))==s.lastIndexOf(s.charAt(i))) {
            	System.out.println("First non repeating character: "+ s.charAt(i));
            	break;
            }
        }
		
		for(int i=0; i<s.length();i++) {
			int temp = 0;
			for(int j=0; j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					temp++;
				}
			}
			if(temp==1) {
				System.out.println(s.charAt(i)+" is non-repeating character");
			} /*else {
				System.out.println(s.charAt(i)+" is repeating character");
			}*/
		}
	}

}
