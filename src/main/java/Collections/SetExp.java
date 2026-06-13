package Collections;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class SetExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<Integer> s = new TreeSet<Integer>();
		s.add(22);
		s.add(6);
		s.add(14);
		
		Iterator<Integer> it = s.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}

	}

}
