package InterviewPrep;

import java.util.HashMap;
import java.util.Map;

public class CharFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "automation";
		s= s.toLowerCase();
		char[] a = s.toCharArray();
		
		//Without Colllection
		boolean[] temp = new boolean[a.length];
		
		for(int i=0;i<a.length;i++) {
			if(temp[i]) {
				continue;
			}
			int count = 1;
			for(int j=i+i; j<a.length; j++) {
				if(a[i]==a[j]) {
					temp[j]=true;
					count++;
				}
			}			
			System.out.println(a[i]+": "+count);
		}
			
		//With Collections
		Map<Character, Integer> map = new HashMap<>();
		for (char ch : s.toCharArray()) {
            // Update the count of the character in the map
			map.put(ch, map.getOrDefault(ch, 0) + 1);
        }		
		System.out.println("\nCharacter Frequencies:");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
	}

}
