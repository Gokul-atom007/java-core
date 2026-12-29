package Stream;
import java.util.*;
public class Even {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,20,25,34,89,38,11,22);
		numbers.stream().filter(n->n%2==0).forEach(System.out::println);
	}

}
