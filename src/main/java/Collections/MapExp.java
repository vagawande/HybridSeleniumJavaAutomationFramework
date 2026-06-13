package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer, String> m = new HashMap<Integer, String>();
		m.put(1, "Apple");
		m.put(2,  "Orange");
		m.put(2, "Mango");
		m.put(3, "Apple");
		
		Iterator<Map.Entry<Integer,String>> it = m.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<Integer, String> e = it.next();
			System.out.println(e.getKey()+" "+e.getValue());
		}

	}

}
