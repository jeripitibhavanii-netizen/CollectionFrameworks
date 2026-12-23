package CollectionFrameworks;
import java.util.*;
public class Arraypractice1 {
	public static void main(String[] args) {
	ArrayList<String> name=new ArrayList<>();
	
	name.add("Ravi");
	name.add("Kiran");
	name.add("Rahul");
	name.add("Suresh");
	System.out.println(name);
	name.add(2,"Arun");
	System.out.println(name);
	System.out.println(name.size());
	name.forEach(s->System.out.println(s));
	name.forEach(System.out::println);
	}
}

