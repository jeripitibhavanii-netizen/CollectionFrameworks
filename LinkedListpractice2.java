package CollectionFrameworks;
import java.util.*;
public class LinkedListpractice2 {
	public static void main(String[] args) {
		LinkedList<Integer> numbers=new LinkedList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		System.out.println(numbers);
		numbers.addFirst(5);
		System.out.println(numbers);
		numbers.addLast(60);
		System.out.println(numbers);
		System.out.println(numbers.removeLast());
		System.out.println(numbers.removeFirst());
		numbers.forEach(n->System.out.println(n));
		
		
		
		
		
		
	}
	

}
