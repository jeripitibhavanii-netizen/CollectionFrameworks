package CollectionFrameworks;
import java.util.*;
public class Treeset {
	public static void main(String[] args) {
		TreeSet<Integer> marks=new TreeSet<>();
		marks.add(100);
		marks.add(40);
		marks.add(60);
		marks.add(80);
		marks.add(90);
		System.out.println(marks);
		System.out.println(marks.first());
		System.out.println(marks.last());
		System.out.println(marks.higher(60));
		System.out.println(marks.lower(80));	
	}

}
