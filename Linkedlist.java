package CollectionFrameworks;
import java.util.*;
public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String> play=new LinkedList<>();
		play.add("song 2");
		play.add("song 3");
		play.add("song 4");
		play.add("song 5");
		System.out.println(play);
		play.addFirst("song 1" );
		System.out.println(play);
		play.addLast("song 4");
		play.removeFirst();
		System.out.println(play);
		play.removeLast();
		
	}
	

}
