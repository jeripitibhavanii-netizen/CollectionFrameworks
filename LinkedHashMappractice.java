package CollectionFrameworks;
import java.util.*;
public class LinkedHashMappractice {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s=new LinkedHashMap<>();
		s.put(101,"Arun");
		s.put(102,"Ravi");
		s.put(103,"Bala");
		s.put(104,"Kumar");
		s.put(105,"Ravi");
		s.put(103, "Manoj");
		System.out.println(s);
		s.put(106, "Arun");
		System.out.println(s);
		s.remove(102);
		System.out.println(s);
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Arun"));
		System.out.println(s.get(103));
		s.forEach((key,value)->System.out.println(key+"="+value));
		
		
		
	}

}
