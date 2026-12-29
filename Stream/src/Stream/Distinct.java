package Stream;
import java.util.*;
public class Distinct {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,20,20,40,40,60);
		numbers.stream()
		.distinct()
		.forEach(System.out::println);
	}

}
