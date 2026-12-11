package map;

import java.util.HashMap;
import java.util.Map;

public class MapImplementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map map = new HashMap();
		
		map.put(101, "Smabho");
		map.put(102, "jambo");
		map.put(103, "Nony");
		map.put(104, "Gunpagt");
		
		//map.clear();
		
		System.out.println(map.containsKey(103));
		System.out.println(map.containsValue("Smabho"));
		System.out.println(map.get(103));
		map.remove(102);
		map.replace(104,"Ravi");
		map.put(null,null);
		map.put(null,"aad");
		
		System.out.println(map);
		

	}

}
