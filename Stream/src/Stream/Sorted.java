package Stream;
import java.util.*;
public class Sorted {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,9,8,7,5,4,4,3,2);
		number.stream()
		.sorted()
		.forEach(System.out::println);
		System.out.println("\n");
		number.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}

}
