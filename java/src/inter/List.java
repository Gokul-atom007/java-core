package inter;
import java.util.*;

public class List {
	public static void main(String[] args) {
		LinkedList<String> play= new LinkedList<>();
		play.add("Song 1");
		play.add("Song 2");
		play.add("Song 3");
		play.addFirst("Song 0");
		play.addLast("Song 4");
		System.out.println(play);
		play.remove("Song 3");
		System.out.println(play);
	}
}
