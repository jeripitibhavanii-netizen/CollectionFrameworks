package CollectionFrameworks;
import java.util.*;
public class Treesetpractice4 {
	public static void main(String[] args) {
		TreeSet<Integer> a=new TreeSet<>();
			a.add(50);
			a.add(10);
			a.add(40);
			a.add(20);
			a.add(30);
			a.add(30);
			System.out.println(a);
			a.add(60);
			System.out.println(a);
			System.out.println(a.remove(20));
			System.out.println(a.contains(40));
			a.forEach(b->System.out.println(b));
			System.out.println(a.last());
			System.out.println(a.size());
		}
	}

