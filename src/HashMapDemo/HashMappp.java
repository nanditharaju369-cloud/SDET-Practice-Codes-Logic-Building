package HashMapDemo;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMappp {

	public static void main(String[] args) {
		HashMap<String,String> hp=new HashMap<String,String>();
		hp.put("R", "Ravi");
		hp.put("V", "Vikas");
		hp.put("J", "John");
		
		System.out.println(hp.get("r"));//because its small letter, hashcode is different for caps and small
	for(Map.Entry<String, String> ent:hp.entrySet()) {
		System.out.println(ent.getKey()+"---->"+ent.getValue());
	}

	}

}
