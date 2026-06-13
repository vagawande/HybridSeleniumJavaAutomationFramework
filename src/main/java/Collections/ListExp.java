package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class ListExp {
	public static void main(String args[]) {
		List<Integer> l = new ArrayList<Integer>();
		l.add(22);
		l.add(6);
		l.add(14);
		
		for(int ele:l) {
			System.out.println(ele);
		}
		Iterator<Integer> it = l.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}

}
