package CollectionFrameworks;
import java.util.*;
public class Hashsetpractice3 {
	public static void main(String[] args) {
		Set<Integer> a= new HashSet<>();
		a.add(101);
		a.add(102);
		a.add(103);
		a.add(104);
		a.add(105);
		a.add(103);
		System.out.println(a);
		a.remove(102);
		System.out.println(a);
		System.out.println(a.contains(104));
		System.out.println(a.size());
		a.forEach(s->System.out.println(s));
	}

}
