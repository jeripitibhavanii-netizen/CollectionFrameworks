package CollectionFrameworks;
import java.util.LinkedHashMap;
import java.util.Map;
public class Linkedhashmap {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s=new LinkedHashMap<>();
		s.put(101, "siri");
		s.put(102, "Bhavani");
		s.put(103, "srini");
		s.put(104, "Laxmi");
		s.put(105, "Lucky");
		System.out.println(s);
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Bhavvi"));
		System.out.println(s.size());
		s.remove(105);
		System.out.println(s);
		s.replace(102,"Bhavvi");
		System.out.println(s);
		System.out.println(s.isEmpty());
		s.getOrDefault(107, "Not Found");
		System.out.println(s.get(107));
		System.out.println(s);
		for(Map.Entry<Integer,String> entry:s.entrySet()) {
			System.out.println(entry.getKey()+entry.getValue());
			
		}
		s.clear();
		System.out.println(s);

	}

}
