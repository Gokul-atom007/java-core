package java8;
import java.util.function.Function;
public class FunctionalInterface {
	public static void main(String[] args) {
		Function<Integer,Integer> i=n -> n*n;
		System.out.println(i.apply(5));
		System.out.println(i.apply(3));
	}

}
