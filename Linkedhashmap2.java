package CollectionFrameworks;
import java.util.LinkedHashMap;
public class Linkedhashmap2 {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> students=new LinkedHashMap<>();
		students.put(101, "siri");
		students.put(102, "Bhavvi");
		students.put(103, "srini");
		students.put(104, "laxmi");
		Object[] Keys = students.keySet().toArray();
		for(int i=0;i<Keys.length;i++) {
			Integer key=(Integer)Keys[i];
			String value=students.get(key);
			System.out.println("Id "+key + " Name "+ value);
			
		}
	}

}
