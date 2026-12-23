package CollectionFrameworks;
import java.util.*;
public class HashMappractice5 {
	public static void main(String[] args) {
		HashMap<Integer,String> a=new HashMap<>();
		a.put(101,"Arun");
		a.put(102,"Ravi");
		a.put(103,"Bala");
		a.put(104,"Kumar");
		a.put(105,"Raj");
		a.put(103,"Manoj");
		a.put(106,"Arun");
		a.remove(102);
		System.out.println(a);
		System.out.println(a.containsKey(104));
		System.out.println(a.containsValue("Arun"));
		System.out.println(a.get(103));
		System.out.println(a.size());
		a.forEach((Key,value)->System.out.println(Key +"="+value));
		
		
		
		
		}
	}

