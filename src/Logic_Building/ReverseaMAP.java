package Logic_Building;

import java.util.HashMap;
import java.util.Map;

public class ReverseaMAP {

	public static void main(String[] args) {
		Map<String,Integer> map=new HashMap<String, Integer>();
		
		map.put("A", 1);
		map.put("B", 2);
		map.put("C", 3);
		
		
		System.out.println(map);
	
	
	Map<Integer,String> reverse=new HashMap<Integer,String>();
for(Map.Entry<String, Integer> data:  map.entrySet()) {
	
	reverse.put(data.getValue(), data.getKey());
}
	System.out.println(reverse);

}
}
