package java8;
import java.util.function.Predicate;
public class Predicat {
	public static void main(String[] args) {
		Predicate<Integer> checkEven = n -> n % 2 == 0;
		System.out.println(checkEven.test(80));
		System.out.println(checkEven.test(23));
	}

}
