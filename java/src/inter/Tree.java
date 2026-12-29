package inter;
import java.util.*;
public class Tree {
	public static void main(String[] args) {
		TreeSet<Integer> marks=new TreeSet<>();
		marks.add(100);
		marks.add(90);
		marks.add(70);
		marks.add(60);
		marks.add(50);
		System.out.println(marks);
		System.out.println(marks.lower(60));
		System.out.println(marks.higher(90));
		
	}

}
